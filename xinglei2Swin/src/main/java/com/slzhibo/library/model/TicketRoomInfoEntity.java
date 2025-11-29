package com.slzhibo.library.model;

import android.text.TextUtils;

public class TicketRoomInfoEntity {
    public String currentUserNum;
    public String income;
    public String ticketRoomSwitch;
    public String totalUserNum;

    public TicketRoomInfoEntity() {
        String str = "0";
        this.totalUserNum = str;
        this.currentUserNum = str;
        this.income = str;
    }

    public boolean isOpenTicketEnterEnable() {
        return TextUtils.equals("1", this.ticketRoomSwitch);
    }

    public void setTicketRoomSwitch(String str) {
        this.ticketRoomSwitch = str;
    }
}
