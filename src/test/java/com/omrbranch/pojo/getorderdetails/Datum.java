package com.omrbranch.pojo.getorderdetails;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Datum {
   
	public int id;
    public String order_no;
    public String duration;
}
