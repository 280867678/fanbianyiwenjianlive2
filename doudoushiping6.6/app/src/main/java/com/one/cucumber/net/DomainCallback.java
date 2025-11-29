package com.one.cucumber.net;

import android.text.TextUtils;
import com.success.wtsecret.p338e.C12005a;
import com.success.wtsecret.wtsecret.AbstractC12051o;
import com.success.wtsecret.wtsecret.C12039j;
import com.success.wtsecret.wtsecret.C12047m;
import com.success.wtsecret.wtsecret.C12050n;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class DomainCallback implements AbstractC12051o {
    private static DomainCallback domainCallback;
    private int curDomainVersion = 0;

    private DomainCallback() {
    }

    public static DomainCallback getInstance() {
        if (domainCallback == null) {
            synchronized (DomainCallback.class) {
                if (domainCallback == null) {
                    domainCallback = new DomainCallback();
                }
            }
        }
        return domainCallback;
    }

    public synchronized void setDomainVersion(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                this.curDomainVersion = Integer.parseInt(str);
                int parseInt = Integer.parseInt(C12005a.m31817b());
                if (this.curDomainVersion > parseInt && C12047m.m31553a().m31532d() != 1) {
                    C12039j.m31560c("当前服务器版本高于本地服务器版本，重新拉取服务器域名配置：curDomainVersion = " + this.curDomainVersion + ", localDomainVersion = " + parseInt);
                    C12050n.m31516a(this);
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
                this.curDomainVersion = 0;
            }
        }
    }

    @Override // com.success.wtsecret.wtsecret.AbstractC12051o
    public void serverConnected(int i, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3) {
        if (2 == i) {
            C12005a.m31816b(String.valueOf(this.curDomainVersion));
        }
    }
}
