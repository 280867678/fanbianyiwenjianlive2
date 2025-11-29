package co.tinode.tinodesdk.model;

import java.io.Serializable;

/* loaded from: classes3.dex */
public class JCCoreUserData implements Serializable {
    private int allowFriend;
    private int allowGroup;
    private int allowStranger;
    String appId;
    String appUserId;
    int applyCount;
    int authority;
    String birthday;
    int button;
    int chartTopic;
    String customerWorkTime;
    String defaultAgentLogo;
    String defaultLogo;
    int friendCount;

    /* renamed from: id */
    long f3967id;
    String index = "#";
    boolean isBusPwd;
    int isOld;
    int level;
    String logo;
    int module;
    String name;
    String nickname;
    int onlineStatus;
    private int orderAgainMode;
    String orderQueueMessage;
    String orderQueueTitle;
    int orderQueueWay;
    int orderTopic;
    String password;
    private int paymentView;
    private String paymentWelcome;
    String queueMessage;
    int sex;
    long tinodeIdDecode;
    String tinodeIdEncode;
    String tips;
    String token;
    int userClass;
    String userHeaderPic;
    String userId;
    String userName;
    String userNickName;
    int viewDay;
    int workOrderQueueWay;
    int worldChannel;

    public String getDefaultAgentLogo() {
        return this.defaultAgentLogo;
    }

    public void setDefaultAgentLogo(String str) {
        this.defaultAgentLogo = str;
    }

    public int getOnlineStatus() {
        return this.onlineStatus;
    }

    public void setOnlineStatus(int i) {
        this.onlineStatus = i;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public long getId() {
        return this.f3967id;
    }

    public void setId(long j) {
        this.f3967id = j;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public String getLogo() {
        return this.logo;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public long getTinodeIdDecode() {
        return this.tinodeIdDecode;
    }

    public void setTinodeIdDecode(long j) {
        this.tinodeIdDecode = j;
    }

    public String getTinodeIdEncode() {
        return this.tinodeIdEncode;
    }

    public void setTinodeIdEncode(String str) {
        this.tinodeIdEncode = str;
    }

    public String getAppId() {
        return this.appId;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public String getAppUserId() {
        return this.appUserId;
    }

    public void setAppUserId(String str) {
        this.appUserId = str;
    }

    public int getIsOld() {
        return this.isOld;
    }

    public void setIsOld(int i) {
        this.isOld = i;
    }

    public int getViewDay() {
        return this.viewDay;
    }

    public void setViewDay(int i) {
        this.viewDay = i;
    }

    public int getOrderAgainMode() {
        return this.orderAgainMode;
    }

    public void setOrderAgainMode(int i) {
        this.orderAgainMode = i;
    }

    public int getPaymentView() {
        return this.paymentView;
    }

    public void setPaymentView(int i) {
        this.paymentView = i;
    }

    public String getPaymentWelcome() {
        return this.paymentWelcome;
    }

    public void setPaymentWelcome(String str) {
        this.paymentWelcome = str;
    }

    public int getAllowStranger() {
        return this.allowStranger;
    }

    public void setAllowStranger(int i) {
        this.allowStranger = i;
    }

    public int getAllowFriend() {
        return this.allowFriend;
    }

    public void setAllowFriend(int i) {
        this.allowFriend = i;
    }

    public int getAllowGroup() {
        return this.allowGroup;
    }

    public void setAllowGroup(int i) {
        this.allowGroup = i;
    }

    public int getSex() {
        return this.sex;
    }

    public void setSex(int i) {
        this.sex = i;
    }

    public String getBirthday() {
        return this.birthday;
    }

    public void setBirthday(String str) {
        this.birthday = str;
    }

    public int getFriendCount() {
        return this.friendCount;
    }

    public void setFriendCount(int i) {
        this.friendCount = i;
    }

    public int getApplyCount() {
        return this.applyCount;
    }

    public void setApplyCount(int i) {
        this.applyCount = i;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getCustomerWorkTime() {
        return this.customerWorkTime;
    }

    public void setCustomerWorkTime(String str) {
        this.customerWorkTime = str;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public int getUserClass() {
        return this.userClass;
    }

    public void setUserClass(int i) {
        this.userClass = i;
    }

    public String getUserNickName() {
        return this.userNickName;
    }

    public void setUserNickName(String str) {
        this.userNickName = str;
    }

    public String getUserHeaderPic() {
        return this.userHeaderPic;
    }

    public void setUserHeaderPic(String str) {
        this.userHeaderPic = str;
    }

    public int getModule() {
        return this.module;
    }

    public void setModule(int i) {
        this.module = i;
    }

    public String getDefaultLogo() {
        return this.defaultLogo;
    }

    public void setDefaultLogo(String str) {
        this.defaultLogo = str;
    }

    public String getIndex() {
        String str = this.index;
        return str == null ? "#" : str;
    }

    public void setIndex(String str) {
        this.index = str;
    }

    public int getOrderTopic() {
        return this.orderTopic;
    }

    public void setOrderTopic(int i) {
        this.orderTopic = i;
    }

    public int getChartTopic() {
        return this.chartTopic;
    }

    public void setChartTopic(int i) {
        this.chartTopic = i;
    }

    public String getOrderQueueTitle() {
        return this.orderQueueTitle;
    }

    public void setOrderQueueTitle(String str) {
        this.orderQueueTitle = str;
    }

    public String getOrderQueueMessage() {
        return this.orderQueueMessage;
    }

    public void setOrderQueueMessage(String str) {
        this.orderQueueMessage = str;
    }

    public int getOrderQueueWay() {
        return this.orderQueueWay;
    }

    public void setOrderQueueWay(int i) {
        this.orderQueueWay = i;
    }

    public boolean isBusPwd() {
        return this.isBusPwd;
    }

    public void setBusPwd(boolean z) {
        this.isBusPwd = z;
    }

    public int getWorkOrderQueueWay() {
        return this.workOrderQueueWay;
    }

    public void setWorkOrderQueueWay(int i) {
        this.workOrderQueueWay = i;
    }

    public String getQueueMessage() {
        return this.queueMessage;
    }

    public void setQueueMessage(String str) {
        this.queueMessage = str;
    }

    public String getTips() {
        return this.tips;
    }

    public void setTips(String str) {
        this.tips = str;
    }

    public int getAuthority() {
        return this.authority;
    }

    public void setAuthority(int i) {
        this.authority = i;
    }

    public int getWorldChannel() {
        return this.worldChannel;
    }

    public void setWorldChannel(int i) {
        this.worldChannel = i;
    }

    public int getButton() {
        return this.button;
    }

    public void setButton(int i) {
        this.button = i;
    }
}
