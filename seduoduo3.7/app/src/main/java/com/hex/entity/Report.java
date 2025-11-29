package com.hex.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class Report {
    @SerializedName("contact")
    public String AgentContact;
    @SerializedName("InviteUrl")
    public String InviteUrl;
    @SerializedName("availble")
    public String availble;
    @SerializedName("binded")
    public boolean binded;
    @SerializedName("expired")
    public String expired;
    @SerializedName("lastver")
    public String lastver;
    @SerializedName("status")
    public int status;
    @SerializedName("switch_times")
    public int switch_times;
    @SerializedName("tried")
    public int tried;
    @SerializedName("userid")
    public int userid;
    @SerializedName("username")
    public String username;
    @SerializedName("adurl")
    public String tui_jian_ad = "";
    @SerializedName("reporhreft")
    public String videoReportUrl = "";
    @SerializedName("hasreport")
    public int ifNeedReport = -1;
    @SerializedName("regaward")
    public int regaward = 30;

    public String toString() {
        return "Report{userid=" + this.userid + ", username='" + this.username + "', availble='" + this.availble + "', expired='" + this.expired + "', tried=" + this.tried + ", binded=" + this.binded + ", status=" + this.status + ", lastver='" + this.lastver + "', AgentContact='" + this.AgentContact + "', InviteUrl='" + this.InviteUrl + "', switch_times=" + this.switch_times + '}';
    }
}
