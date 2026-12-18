package com.mibbeun.amt.Map;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.mibbeun.utils.Vo.AtchFileVo;
import com.mibbeun.utils.Vo.AtchFileSVo;


@Mapper
public interface GroupFileMap {  
		AtchFileVo  SelectGroupFile(AtchFileVo atchFileVo);

		List<AtchFileVo>  SelectGroupFileList(AtchFileVo atchFileVo);

		int InsertGroupFile(AtchFileVo atchFileVo);


		int UpdateGroupFile(AtchFileVo atchFileVo);

		int DeleteGroupFile(AtchFileVo atchFileVo);
		
		int DeleteGroupFileAll(AtchFileVo atchFileVo);

		int MergeGroupFile(AtchFileVo atchFileVo);
}