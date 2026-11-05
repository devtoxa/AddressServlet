package com.address.model;

import java.util.ArrayList;

public interface SAddrDAO {
	//추가
   public void insert(AddrDTO address);
	//전체보기(검색 없음)
	public ArrayList<AddrDTO> getList();
	//상세보기
	public AddrDTO detail(int num);
	//수정
	public void update(AddrDTO address);
	//삭제
	public void delete(int num);
	//전체보기(검색)
	public ArrayList<AddrDTO> searchList(String field, String word);
	//개수(검색 없음)
	public int getCount();
	//개수(검색)
	public int searchCount(String field, String word);
	//우편번호검색
	public ArrayList<ZipDTO> zipRead(String dong);

}
