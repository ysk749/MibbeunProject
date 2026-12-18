package com.mibbeun.amt.Controller;
import java.io.IOException;
import java.util.List;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.mibbeun.amt.Service.GroupFileService;
import com.mibbeun.utils.Vo.AtchFileVo;
import com.mibbeun.utils.Vo.AtchFileSVo;

@RestController
@RequestMapping("/")

public class GroupFileController {  
	@Autowired
	GroupFileService groupFileService;

	// One Select
	@RequestMapping(value="/groupFileOneID",method= {RequestMethod.POST})
	public AtchFileVo SelectGroupFileOne(@RequestBody AtchFileVo atchFileVo ) { 
		AtchFileVo inputAtchFileVo = new AtchFileVo();
		BeanUtils.copyProperties(atchFileVo, inputAtchFileVo);
		AtchFileVo oneAtchFileVo = groupFileService.groupFileOneData(inputAtchFileVo);
		return oneAtchFileVo;
	}

	// Select List

	@RequestMapping(value="/groupFileListID",method= {RequestMethod.POST})
	public AtchFileSVo SelectGroupFileList(@RequestBody AtchFileVo atchFileVo ) { 
		AtchFileVo inputAtchFileVo =  new AtchFileVo();
		BeanUtils.copyProperties(atchFileVo, inputAtchFileVo);
		List<AtchFileVo> atchFileListVo = groupFileService.groupFileListData(inputAtchFileVo);
		AtchFileSVo atchFileSVo =  new AtchFileSVo();
		atchFileSVo.setAtchFileListVo(atchFileListVo);
		return atchFileSVo;
	}

	// insert
	@RequestMapping(value="/insertGroupFileID",method= {RequestMethod.POST})
	public AtchFileVo InsertGroupFile(@RequestBody AtchFileVo atchFileVo ) throws Exception { 
		int iResult = groupFileService.insertGroupFile(atchFileVo);
		return atchFileVo;
	}
	
	// update
	@RequestMapping(value="/updateGroupFileID",method= {RequestMethod.POST})
	public AtchFileVo updateGroupFile(@RequestBody AtchFileVo atchFileVo ) throws Exception { 
		int iResult = groupFileService.updateGroupFile(atchFileVo);
		return atchFileVo;
	}

	// delete
	@RequestMapping(value="/deleteGroupFileID",method= {RequestMethod.POST})
	public AtchFileVo DeleteGroupFile(@RequestBody AtchFileVo atchFileVo ) throws Exception { 
		int iResult = groupFileService.deleteGroupFile(atchFileVo);
		return atchFileVo;
	}

	// Merge List
	@RequestMapping(value="/mergegroupFileID",method= {RequestMethod.POST})
	public AtchFileVo MergeGroupFileList(@RequestBody AtchFileSVo atchFileSVo ) { 
		int iResult = 0;
		AtchFileVo atchFileVo = new AtchFileVo();
		atchFileVo.setInsertCode(atchFileSVo.getInsertCode());
		groupFileService.deleteGroupFileAll(atchFileVo);
		for(AtchFileVo vo : atchFileSVo.getAtchFileListVo()) {
			iResult = iResult + groupFileService.mergeGroupFile(vo);
		}
		BeanUtils.copyProperties(atchFileSVo, atchFileVo);
		return atchFileVo;
	}
}