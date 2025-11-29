package com.one.cucumber.p278c.p279a;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.one.cucumber.utils.C10680c;
import java.net.URL;
import p026c.p027a.C1002b;

/* renamed from: com.one.cucumber.c.a.g */
/* loaded from: classes4.dex */
public class RunnableC8882g implements Handler.Callback, Runnable {

    /* renamed from: a */
    private static final String f28843a = "URLCheckRunnable";

    /* renamed from: b */
    private final int f28844b = 1;

    /* renamed from: c */
    private final int f28845c = 2;

    /* renamed from: d */
    private final int f28846d = 3;

    /* renamed from: e */
    private final String f28847e = "key_url";

    /* renamed from: f */
    private final String f28848f = "key_error";

    /* renamed from: g */
    private AbstractC8875c f28849g;

    /* renamed from: h */
    private String f28850h;

    /* renamed from: i */
    private Handler f28851i;

    public RunnableC8882g(String str, AbstractC8875c cVar) {
        if (cVar != null) {
            C1002b.m70391a(f28843a).mo70352c("URLCheckRunnable: %s", str);
            this.f28849g = cVar;
            this.f28850h = str;
            this.f28851i = new Handler(this);
            return;
        }
        throw new NullPointerException("onNetCheckListener == null");
    }

    @Override // java.lang.Runnable
    public void run() {
        C1002b.m70391a(f28843a).mo70352c("run: 被检查的URL = %s", this.f28850h);
        if (!C10680c.m36261w()) {
            C1002b.m70391a(f28843a).mo70346e("run: 没有网络", new Object[0]);
            this.f28851i.sendEmptyMessage(3);
        } else if (TextUtils.isEmpty(this.f28850h)) {
            this.f28851i.sendMessage(m41459a(2, "key_error", new NullPointerException("传入URL为空")));
        } else {
            C1002b.m70391a(f28843a).mo70352c("run: 有网络，继续检查", new Object[0]);
            try {
                new URL(this.f28850h).openStream().close();
                C1002b.m70391a(f28843a).mo70352c("run: URL正确", new Object[0]);
                this.f28851i.sendMessage(m41458a(1, "key_url", this.f28850h));
            } catch (Exception e) {
                e.printStackTrace();
                C1002b.m70391a(f28843a).mo70346e("run: URL无效: %s", e.getMessage());
                this.f28851i.sendMessage(m41459a(2, "key_error", e));
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f28849g != null) {
            int i = message.what;
            if (i == 1) {
                this.f28849g.mo38843a(m41456a(message, "key_url", ""));
                return false;
            } else if (i == 2) {
                this.f28849g.mo38844a(m41457a(message, "key_error"));
                return false;
            } else if (i != 3) {
                return false;
            } else {
                this.f28849g.mo38855a();
                return false;
            }
        } else {
            throw new NullPointerException("onNetCheckListener = null");
        }
    }

    /* renamed from: a */
    private Message m41458a(int i, String str, String str2) {
        Message obtain = Message.obtain();
        obtain.what = i;
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        obtain.setData(bundle);
        return obtain;
    }

    /* renamed from: a */
    private Message m41459a(int i, String str, Exception exc) {
        Message obtain = Message.obtain();
        obtain.what = i;
        Bundle bundle = new Bundle();
        bundle.putSerializable(str, exc);
        obtain.setData(bundle);
        return obtain;
    }

    /* renamed from: a */
    private String m41456a(Message message, String str, String str2) {
        return message.getData().getString(str, str2);
    }

    /* renamed from: a */
    private Exception m41457a(Message message, String str) {
        return (Exception) message.getData().getSerializable(str);
    }
}
