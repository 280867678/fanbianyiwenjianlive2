package co.tinode.tinodesdk.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class JCMyOrderData implements Serializable {
    int agentComment;
    int agentId;
    String agentLogo;
    String agentName;
    String agentNickname;
    String agentTinodeIdDecode;
    String agentTinodeIdEncode;
    String agentTotal;
    String agentUser;
    long amount;
    String appId;
    String appName;
    String businessId;
    String buyCount;
    long buyNum;
    int buyType;
    String createTime;
    String currentTime;
    String downvoteTotal;
    int duration;
    String endTime;
    String failureAmount;
    String failureCount;

    /* renamed from: id */
    String f3969id;
    int imStatus;
    String logo;
    String nowadaysFailureCount;
    String nowadaysSuccessAmount;
    String nowadaysSuccessCount;
    String nowadaysTotal;
    String onlineAgent;
    int orderTimeOut;
    int orderType;
    Long payAmount;
    int payWay;
    String plateformName;
    String platformId;
    String processingCount;
    String queueNo;
    String reachValue;
    long rechargeMoney;
    int resultStatus;
    long shouldAmount;
    long singlePrice;
    String skuId;
    String skuName;
    int status;
    String successAmount;
    String successCount;
    String total;
    int type;
    String typeName;
    String upvotePercentage;
    String upvoteTotal;
    int userClass;
    int userComment;
    int userId;
    String userLogo;
    String userTinodeIdDecode;
    String userTinodeIdEncode;
    int waitingCount;
    String workingAgent;

    public String getSkuName() {
        return this.skuName;
    }

    public void setSkuName(String str) {
        this.skuName = str;
    }

    public String getReachValue() {
        return this.reachValue;
    }

    public void setReachValue(String str) {
        this.reachValue = str;
    }

    public long getRechargeMoney() {
        return this.rechargeMoney;
    }

    public void setRechargeMoney(long j) {
        this.rechargeMoney = j;
    }

    public long getShouldAmount() {
        return this.shouldAmount;
    }

    public void setShouldAmount(long j) {
        this.shouldAmount = j;
    }

    public String getUserLogo() {
        return this.userLogo;
    }

    public void setUserLogo(String str) {
        this.userLogo = str;
    }

    public String getAgentLogo() {
        return this.agentLogo;
    }

    public void setAgentLogo(String str) {
        this.agentLogo = str;
    }

    public long getAmount() {
        return this.amount;
    }

    public void setAmount(long j) {
        this.amount = j;
    }

    public Long getPayAmount() {
        return this.payAmount;
    }

    public void setPayAmount(Long l) {
        this.payAmount = l;
    }

    public int getImStatus() {
        return this.imStatus;
    }

    public void setImStatus(int i) {
        this.imStatus = i;
    }

    public int getOrderType() {
        return this.orderType;
    }

    public void setOrderType(int i) {
        this.orderType = i;
    }

    public String getId() {
        return this.f3969id;
    }

    public void setId(String str) {
        this.f3969id = str;
    }

    public String getAppId() {
        return this.appId;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public String getAppName() {
        return this.appName;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public String getPlatformId() {
        return this.platformId;
    }

    public void setPlatformId(String str) {
        this.platformId = str;
    }

    public int getUserId() {
        return this.userId;
    }

    public void setUserId(int i) {
        this.userId = i;
    }

    public String getBusinessId() {
        return this.businessId;
    }

    public void setBusinessId(String str) {
        this.businessId = str;
    }

    public String getAgentUser() {
        return this.agentUser;
    }

    public void setAgentUser(String str) {
        this.agentUser = str;
    }

    public String getAgentNickname() {
        return this.agentNickname;
    }

    public void setAgentNickname(String str) {
        this.agentNickname = str;
    }

    public int getStatus() {
        int i = this.status;
        if (i == 9) {
            return 1;
        }
        return i;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String getCurrentTime() {
        return this.currentTime;
    }

    public void setCurrentTime(String str) {
        this.currentTime = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getPayWay() {
        return this.payWay;
    }

    public void setPayWay(int i) {
        this.payWay = i;
    }

    public int getBuyType() {
        return this.buyType;
    }

    public void setBuyType(int i) {
        this.buyType = i;
    }

    public String getBuyCount() {
        return this.buyCount;
    }

    public void setBuyCount(String str) {
        this.buyCount = str;
    }

    public int getUserComment() {
        return this.userComment;
    }

    public void setUserComment(int i) {
        this.userComment = i;
    }

    public int getAgentComment() {
        return this.agentComment;
    }

    public void setAgentComment(int i) {
        this.agentComment = i;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public int getAgentId() {
        return this.agentId;
    }

    public void setAgentId(int i) {
        this.agentId = i;
    }

    public String getTotal() {
        return this.total;
    }

    public void setTotal(String str) {
        this.total = str;
    }

    public String getSuccessAmount() {
        return this.successAmount;
    }

    public void setSuccessAmount(String str) {
        this.successAmount = str;
    }

    public String getSuccessCount() {
        return this.successCount;
    }

    public void setSuccessCount(String str) {
        this.successCount = str;
    }

    public String getProcessingCount() {
        return this.processingCount;
    }

    public void setProcessingCount(String str) {
        this.processingCount = str;
    }

    public String getFailureCount() {
        return this.failureCount;
    }

    public void setFailureCount(String str) {
        this.failureCount = str;
    }

    public String getFailureAmount() {
        return this.failureAmount;
    }

    public void setFailureAmount(String str) {
        this.failureAmount = str;
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public String getNowadaysTotal() {
        return this.nowadaysTotal;
    }

    public void setNowadaysTotal(String str) {
        this.nowadaysTotal = str;
    }

    public String getNowadaysSuccessAmount() {
        return this.nowadaysSuccessAmount;
    }

    public void setNowadaysSuccessAmount(String str) {
        this.nowadaysSuccessAmount = str;
    }

    public String getNowadaysSuccessCount() {
        return this.nowadaysSuccessCount;
    }

    public void setNowadaysSuccessCount(String str) {
        this.nowadaysSuccessCount = str;
    }

    public String getNowadaysFailureCount() {
        return this.nowadaysFailureCount;
    }

    public void setNowadaysFailureCount(String str) {
        this.nowadaysFailureCount = str;
    }

    public String getAgentTotal() {
        return this.agentTotal;
    }

    public void setAgentTotal(String str) {
        this.agentTotal = str;
    }

    public String getOnlineAgent() {
        return this.onlineAgent;
    }

    public void setOnlineAgent(String str) {
        this.onlineAgent = str;
    }

    public String getWorkingAgent() {
        return this.workingAgent;
    }

    public void setWorkingAgent(String str) {
        this.workingAgent = str;
    }

    public String getUpvoteTotal() {
        return this.upvoteTotal;
    }

    public void setUpvoteTotal(String str) {
        this.upvoteTotal = str;
    }

    public String getDownvoteTotal() {
        return this.downvoteTotal;
    }

    public void setDownvoteTotal(String str) {
        this.downvoteTotal = str;
    }

    public String getUpvotePercentage() {
        return this.upvotePercentage;
    }

    public void setUpvotePercentage(String str) {
        this.upvotePercentage = str;
    }

    public String getPlateformName() {
        return this.plateformName;
    }

    public void setPlateformName(String str) {
        this.plateformName = str;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public String getQueueNo() {
        return this.queueNo;
    }

    public void setQueueNo(String str) {
        this.queueNo = str;
    }

    public int getWaitingCount() {
        return this.waitingCount;
    }

    public void setWaitingCount(int i) {
        this.waitingCount = i;
    }

    public String getAgentTinodeIdDecode() {
        return this.agentTinodeIdDecode;
    }

    public void setAgentTinodeIdDecode(String str) {
        this.agentTinodeIdDecode = str;
    }

    public String getAgentTinodeIdEncode() {
        return this.agentTinodeIdEncode;
    }

    public void setAgentTinodeIdEncode(String str) {
        this.agentTinodeIdEncode = str;
    }

    public String getUserTinodeIdDecode() {
        return this.userTinodeIdDecode;
    }

    public void setUserTinodeIdDecode(String str) {
        this.userTinodeIdDecode = str;
    }

    public String getUserTinodeIdEncode() {
        return this.userTinodeIdEncode;
    }

    public void setUserTinodeIdEncode(String str) {
        this.userTinodeIdEncode = str;
    }

    public int getResultStatus() {
        return this.resultStatus;
    }

    public void setResultStatus(int i) {
        this.resultStatus = i;
    }

    public int getOrderTimeOut() {
        return this.orderTimeOut;
    }

    public void setOrderTimeOut(int i) {
        this.orderTimeOut = i;
    }

    public String getTypeName() {
        return this.typeName;
    }

    public void setTypeName(String str) {
        this.typeName = str;
    }

    public String getLogo() {
        return this.logo;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public String getAgentName() {
        return this.agentName;
    }

    public void setAgentName(String str) {
        this.agentName = str;
    }

    public int getUserClass() {
        return this.userClass;
    }

    public void setUserClass(int i) {
        this.userClass = i;
    }

    public String getSkuId() {
        return this.skuId;
    }

    public void setSkuId(String str) {
        this.skuId = str;
    }

    public long getBuyNum() {
        return this.buyNum;
    }

    public void setBuyNum(long j) {
        this.buyNum = j;
    }

    public long getSinglePrice() {
        return this.singlePrice;
    }

    public void setSinglePrice(long j) {
        this.singlePrice = j;
    }
}
