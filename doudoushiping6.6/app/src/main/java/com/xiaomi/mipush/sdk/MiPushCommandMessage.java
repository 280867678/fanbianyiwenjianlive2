package com.xiaomi.mipush.sdk;

import android.os.Bundle;
import com.alipay.sdk.util.C2794j;
import com.xiaomi.mipush.sdk.PushMessageHandler;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class MiPushCommandMessage implements PushMessageHandler.AbstractC16689a {

    /* renamed from: a */
    private static final String f52450a = "command";

    /* renamed from: b */
    private static final String f52451b = "resultCode";

    /* renamed from: c */
    private static final String f52452c = "reason";

    /* renamed from: d */
    private static final String f52453d = "commandArguments";

    /* renamed from: e */
    private static final String f52454e = "category";
    private static final long serialVersionUID = 1;
    private String category;
    private String command;
    private List<String> commandArguments;
    private String reason;
    private long resultCode;

    public static MiPushCommandMessage fromBundle(Bundle bundle) {
        MiPushCommandMessage miPushCommandMessage = new MiPushCommandMessage();
        miPushCommandMessage.command = bundle.getString(f52450a);
        miPushCommandMessage.resultCode = bundle.getLong(f52451b);
        miPushCommandMessage.reason = bundle.getString(f52452c);
        miPushCommandMessage.commandArguments = bundle.getStringArrayList(f52453d);
        miPushCommandMessage.category = bundle.getString(f52454e);
        return miPushCommandMessage;
    }

    public String getCategory() {
        return this.category;
    }

    public String getCommand() {
        return this.command;
    }

    public List<String> getCommandArguments() {
        return this.commandArguments;
    }

    public String getReason() {
        return this.reason;
    }

    public long getResultCode() {
        return this.resultCode;
    }

    public void setCategory(String str) {
        this.category = str;
    }

    public void setCommand(String str) {
        this.command = str;
    }

    public void setCommandArguments(List<String> list) {
        this.commandArguments = list;
    }

    public void setReason(String str) {
        this.reason = str;
    }

    public void setResultCode(long j) {
        this.resultCode = j;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString(f52450a, this.command);
        bundle.putLong(f52451b, this.resultCode);
        bundle.putString(f52452c, this.reason);
        List<String> list = this.commandArguments;
        if (list != null) {
            bundle.putStringArrayList(f52453d, (ArrayList) list);
        }
        bundle.putString(f52454e, this.category);
        return bundle;
    }

    public String toString() {
        return "command={" + this.command + "}, resultCode={" + this.resultCode + "}, reason={" + this.reason + "}, category={" + this.category + "}, commandArguments={" + this.commandArguments + C2794j.f5766d;
    }
}
