package com.pm.liquidlink.model;

import android.text.TextUtils;
import java.io.Serializable;
import kotlin.text.Typography;

public class AppData implements Serializable {
    public String channel;
    public String data;

    public AppData() {
        String str = "";
        this.channel = str;
        this.data = str;
    }

    public String getChannel() {
        return this.channel;
    }

    public String getData() {
        return this.data;
    }

    public boolean isEmpty() {
        return TextUtils.isEmpty(getChannel()) && TextUtils.isEmpty(getData());
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public void setData(String str) {
        this.data = str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("{");
        stringBuilder.append("\"channel\":\"");
        stringBuilder.append(this.channel);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"data\":\"");
        stringBuilder.append(this.data);
        stringBuilder.append(Typography.quote);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
