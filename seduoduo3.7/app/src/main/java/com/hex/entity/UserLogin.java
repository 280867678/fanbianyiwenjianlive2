package com.hex.entity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class UserLogin {
    @SerializedName("AgentContact")
    public String AgentContact;
    @SerializedName("availble")
    public String availble;
    @SerializedName("binded")
    public boolean binded;
    @SerializedName("lastver")
    public String lastver;
    @SerializedName("status")
    public int status;
    @SerializedName("tried")
    public int tried;
    @SerializedName("username")
    public String username;
    @SerializedName("userid")
    public int userid = -1;
    @SerializedName("expired")
    public String expired = "";
    @SerializedName("token")
    public String token = "";
    @SerializedName("buy_count")
    public int buy_count = 0;
    @SerializedName("discount")
    public boolean discount = false;
    @SerializedName("reduce_money")
    public int reduce_money = 0;
}
