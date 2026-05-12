package com.kh.web.member.service;

import org.apache.ibatis.session.SqlSession;

import com.kh.animal.common.Template;
import com.kh.web.member.model.dao.MemberDao;
import com.kh.web.member.model.dto.MemberDto;

public class MemberService {

    private MemberDao dao = new MemberDao();

    public int signup(MemberDto member) {

        SqlSession session = Template.getSqlSession();

        int result = dao.insertMember(session, member);

        if(result > 0) {
            session.commit();
        } 
            
        

        session.close();

        return result;
    }
}
