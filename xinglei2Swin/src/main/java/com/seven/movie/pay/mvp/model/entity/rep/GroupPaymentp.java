package com.seven.movie.pay.mvp.model.entity.rep;

import com.seven.movie.commonservice.cache.session.SessionManager;

public class GroupPaymentp {
    private String agentService;
    private int businessType;
    private String dealAmount;
    private int dealCoin;
    private String depositAmount;
    private int depositType;
    private int goodsId;
    private String goodsName;
    private int isFirst;
    private long newOrderTime;
    private String orderAmount;
    private int orderCoin;
    private String orderId;
    private String orderStatus;
    private String orderTime;
    private String upPhoto;
    private int upPhotoMinutes;
    private Boolean upPhotoSwitch;

    public long getNewOrderTime() {
        return this.newOrderTime;
    }

    public void setNewOrderTime(long j) {
        this.newOrderTime = j;
    }

    public int getUpPhotoMinutes() {
        return this.upPhotoMinutes;
    }

    public void setUpPhotoMinutes(int i) {
        this.upPhotoMinutes = i;
    }

    public String getUpPhoto() {
        return this.upPhoto;
    }

    public void setUpPhoto(String str) {
        this.upPhoto = str;
    }

    public Boolean getUpPhotoSwitch() {
        return this.upPhotoSwitch;
    }

    public void setUpPhotoSwitch(Boolean bool) {
        this.upPhotoSwitch = bool;
    }

    public String getAgentService() {
        return this.agentService;
    }

    public void setAgentService(String str) {
        this.agentService = str;
    }

    public String getDealAmount() {
        return this.dealAmount;
    }

    public void setDealAmount(String str) {
        this.dealAmount = str;
    }

    public int getDealCoin() {
        return this.dealCoin;
    }

    public void setDealCoin(int i) {
        this.dealCoin = i;
    }

    public String getDepositAmount() {
        return this.depositAmount;
    }

    public void setDepositAmount(String str) {
        this.depositAmount = str;
    }

    public String getGoodsName() {
        return this.goodsName;
    }

    public void setGoodsName(String str) {
        this.goodsName = str;
    }

    public String getOrderAmount() {
        return this.orderAmount;
    }

    public void setOrderAmount(String str) {
        this.orderAmount = str;
    }

    public int getOrderCoin() {
        return this.orderCoin;
    }

    public void setOrderCoin(int i) {
        this.orderCoin = i;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public String getOrderStatus() {
        return this.orderStatus;
    }

    public void setOrderStatus(String str) {
        this.orderStatus = str;
    }

    public String getOrderTime() {
        return this.orderTime;
    }

    public void setOrderTime(String str) {
        this.orderTime = str;
    }

    public int getBusinessType() {
        return this.businessType;
    }

    public void setBusinessType(int i) {
        this.businessType = i;
    }

    public int getGoodsId() {
        return this.goodsId;
    }

    public void setGoodsId(int i) {
        this.goodsId = i;
    }

    public int getIsFirst() {
        return this.isFirst;
    }

    public void setIsFirst(int i) {
        this.isFirst = i;
    }

    public int getDepositType() {
        return this.depositType;
    }

    public void setDepositType(int i) {
        this.depositType = i;
    }

    public String getDepositTypeString() {
        int i = this.depositType;
        if (i == 1) {
            return "人工充值";
        }
        if (i == 2) {
            return "自助充值";
        }
        return i == 3 ? "钱包支付" : "";
    }

    public boolean isNeedUpload() {
        return SessionManager.getDefault().getDiffServerTime() - this.newOrderTime > ((long) ((this.upPhotoMinutes * 60000) / 1000));
    }
}
