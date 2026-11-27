package com.My_Project.Order_Service.Dto;

public class OrderResponseDTO {
	
		private Long orderid ;
		private Long productid ;
		private int quantity ;
		private double totalprice ;
		
		// Product Details
		
		private String productname ;
		private double productprice ;
	
		
		
		public Long getOrderid() {
			return orderid;
		}
		public void setOrderid(Long orderid) {
			this.orderid = orderid;
		}
		public Long getProductid() {
			return productid;
		}
		public void setProductid(Long productid) {
			this.productid = productid;
		}
		public int getQuantity() {
			return quantity;
		}
		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}
		public double getTotalprice() {
			return totalprice;
		}
		public void setTotalprice(double totalprice) {
			this.totalprice = totalprice;
		}
		public String getProductname() {
			return productname;
		}
		public void setProductname(String productname) {
			this.productname = productname;
		}
		public double getProductprice() {
			return productprice;
		}
		public void setProductprice(double productprice) {
			this.productprice = productprice;
		}
		
		
}
