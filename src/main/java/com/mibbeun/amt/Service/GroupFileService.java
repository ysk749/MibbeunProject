package com.mibbeun.amt.Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.repository.query.Param;
import com.mibbeun.amt.Map.GroupFileMap;
import com.mibbeun.utils.Vo.AtchFileVo;
import com.mibbeun.utils.Vo.AtchFileSVo;

@Service
public class GroupFileService {  
	@Autowired
	GroupFileMap groupFileMap;

	// One Select
	public AtchFileVo groupFileOneData(AtchFileVo atchFileVo ) { 
		return groupFileMap.SelectGroupFile(atchFileVo);
	}
	// List Select
	public List<AtchFileVo> groupFileListData(AtchFileVo atchFileVo ) { 
		return groupFileMap.SelectGroupFileList(atchFileVo);
	}
	// insert
	public int insertGroupFile(AtchFileVo atchFileVo ) { 
		return groupFileMap.InsertGroupFile(atchFileVo);
	}

	// update
	public int updateGroupFile(AtchFileVo atchFileVo ) { 
		return groupFileMap.UpdateGroupFile(atchFileVo);
	}
	// delete
	public int deleteGroupFile(AtchFileVo atchFileVo ) { 
		return groupFileMap.DeleteGroupFile(atchFileVo);
	}
	public int deleteGroupFileAll(AtchFileVo atchFileVo ) { 
		return groupFileMap.DeleteGroupFileAll(atchFileVo);
	}
	// Merge
	public int mergeGroupFile(AtchFileVo atchFileVo ) { 
		return groupFileMap.MergeGroupFile(atchFileVo);
	}
}