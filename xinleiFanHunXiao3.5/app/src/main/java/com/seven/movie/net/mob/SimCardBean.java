package com.seven.movie.net.mob;

/* loaded from: classes14.dex */
public class SimCardBean {
    private static final String TAG = "SimCardBean";
    private boolean isHaveCard;
    private boolean isTwoCard;
    private String meid;
    private String operator;
    private String sim1IccId;
    private String sim1Imei;
    private String sim1Imsi;
    private String sim1ImsiOperator;
    private boolean sim1Ready;
    private String sim1carrierName;
    private String sim1mcc;
    private String sim1mnc;
    private String sim2IccId;
    private String sim2Imei;
    private String sim2Imsi;
    private String sim2ImsiOperator;
    private boolean sim2Ready;
    private String sim2carrierName;
    private String sim2mcc;
    private String sim2mnc;
    private int simSlotIndex = -1;
    private int sim1SimId = -1;
    private int sim2SimId = -1;
    private int sim1subId = -1;
    private int sim2subId = -1;

    public String getSim1Imei() {
        return this.sim1Imei;
    }

    public void setSim1Imei(String str) {
        this.sim1Imei = str;
    }

    public String getSim2Imei() {
        return this.sim2Imei;
    }

    public void setSim2Imei(String str) {
        this.sim2Imei = str;
    }

    public String getSim1Imsi() {
        return this.sim1Imsi;
    }

    public void setSim1Imsi(String str) {
        this.sim1Imsi = str;
    }

    public String getSim2Imsi() {
        return this.sim2Imsi;
    }

    public void setSim2Imsi(String str) {
        this.sim2Imsi = str;
    }

    public int getSimSlotIndex() {
        return this.simSlotIndex;
    }

    public void setSimSlotIndex(int i) {
        this.simSlotIndex = i;
    }

    public String getMeid() {
        return this.meid;
    }

    public void setMeid(String str) {
        this.meid = str;
    }

    public String getSim1ImsiOperator() {
        return this.sim1ImsiOperator;
    }

    public void setSim1ImsiOperator(String str) {
        this.sim1ImsiOperator = str;
    }

    public String getSim2ImsiOperator() {
        return this.sim2ImsiOperator;
    }

    public void setSim2ImsiOperator(String str) {
        this.sim2ImsiOperator = str;
    }

    public boolean isSim1Ready() {
        return this.sim1Ready;
    }

    public void setSim1Ready(boolean z) {
        this.sim1Ready = z;
    }

    public boolean isSim2Ready() {
        return this.sim2Ready;
    }

    public void setSim2Ready(boolean z) {
        this.sim2Ready = z;
    }

    public boolean isTwoCard() {
        return this.isTwoCard;
    }

    public void setTwoCard(boolean z) {
        this.isTwoCard = z;
    }

    public boolean isHaveCard() {
        return this.isHaveCard;
    }

    public void setHaveCard(boolean z) {
        this.isHaveCard = z;
    }

    public String getSim1IccId() {
        return this.sim1IccId;
    }

    public void setSim1IccId(String str) {
        this.sim1IccId = str;
    }

    public String getSim2IccId() {
        return this.sim2IccId;
    }

    public void setSim2IccId(String str) {
        this.sim2IccId = str;
    }

    public int getSim1SimId() {
        return this.sim1SimId;
    }

    public void setSim1SimId(int i) {
        this.sim1SimId = i;
    }

    public int getSim2SimId() {
        return this.sim2SimId;
    }

    public void setSim2SimId(int i) {
        this.sim2SimId = i;
    }

    public int getSim1subId() {
        return this.sim1subId;
    }

    public void setSim1subId(int i) {
        this.sim1subId = i;
    }

    public int getSim2subId() {
        return this.sim2subId;
    }

    public void setSim2subId(int i) {
        this.sim2subId = i;
    }

    public String getSim1mcc() {
        return this.sim1mcc;
    }

    public void setSim1mcc(String str) {
        this.sim1mcc = str;
    }

    public String getSim2mcc() {
        return this.sim2mcc;
    }

    public void setSim2mcc(String str) {
        this.sim2mcc = str;
    }

    public String getSim1mnc() {
        return this.sim1mnc;
    }

    public void setSim1mnc(String str) {
        this.sim1mnc = str;
    }

    public String getSim2mnc() {
        return this.sim2mnc;
    }

    public void setSim2mnc(String str) {
        this.sim2mnc = str;
    }

    public String getSim1carrierName() {
        return this.sim1carrierName;
    }

    public void setSim1carrierName(String str) {
        this.sim1carrierName = str;
    }

    public String getSim2carrierName() {
        return this.sim2carrierName;
    }

    public void setSim2carrierName(String str) {
        this.sim2carrierName = str;
    }

    public String getOperator() {
        return this.operator;
    }

    public void setOperator(String str) {
        this.operator = str;
    }
}
