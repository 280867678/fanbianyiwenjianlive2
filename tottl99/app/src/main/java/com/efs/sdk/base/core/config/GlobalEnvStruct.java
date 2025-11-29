package com.efs.sdk.base.core.config;

import android.content.Context;
import android.os.Message;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.efs.sdk.base.observer.IEfsReporterObserver;
import com.efs.sdk.base.processor.action.ILogEncryptAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class GlobalEnvStruct {

    /* renamed from: a */
    private String f15188a;

    /* renamed from: b */
    private String f15189b;

    /* renamed from: h */
    private String f15195h;

    /* renamed from: m */
    private ILogEncryptAction f15200m;
    public Context mAppContext;

    /* renamed from: c */
    private boolean f15190c = true;

    /* renamed from: d */
    private boolean f15191d = true;

    /* renamed from: e */
    private boolean f15192e = false;

    /* renamed from: f */
    private Boolean f15193f = null;

    /* renamed from: g */
    private boolean f15194g = false;

    /* renamed from: i */
    private boolean f15196i = false;
    public long configRefreshDelayMills = 5000;

    /* renamed from: j */
    private long f15197j = 10000;

    /* renamed from: k */
    private long f15198k = 10000;

    /* renamed from: l */
    private Map<String, String> f15199l = new HashMap(5);

    /* renamed from: n */
    private ConcurrentHashMap<Integer, List<ValueCallback<Pair<Message, Message>>>> f15201n = new ConcurrentHashMap<>();

    /* renamed from: o */
    private List<IEfsReporterObserver> f15202o = new ArrayList(5);

    public void addConfigObserver(IEfsReporterObserver iEfsReporterObserver) {
        if (!this.f15202o.contains(iEfsReporterObserver)) {
            this.f15202o.add(iEfsReporterObserver);
        }
    }

    public void addPublicParams(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        HashMap hashMap = new HashMap(this.f15199l);
        hashMap.putAll(map);
        this.f15199l = hashMap;
    }

    public String getAppid() {
        return this.f15188a;
    }

    public List<ValueCallback<Pair<Message, Message>>> getCallback(int i) {
        return (!this.f15201n.containsKey(Integer.valueOf(i)) || this.f15201n.get(Integer.valueOf(i)) == null) ? Collections.emptyList() : this.f15201n.get(Integer.valueOf(i));
    }

    public List<IEfsReporterObserver> getEfsReporterObservers() {
        return this.f15202o;
    }

    public ILogEncryptAction getLogEncryptAction() {
        return this.f15200m;
    }

    public long getLogSendDelayMills() {
        return this.f15197j;
    }

    public long getLogSendIntervalMills() {
        return this.f15198k;
    }

    public Map<String, String> getPublicParamMap() {
        Map<String, String> map = this.f15199l;
        return map == null ? Collections.emptyMap() : map;
    }

    public String getSecret() {
        return this.f15189b;
    }

    public String getUid() {
        return this.f15195h;
    }

    public boolean isDebug() {
        return this.f15192e;
    }

    public boolean isEnableSendLog() {
        return this.f15191d;
    }

    public boolean isEnableWaStat() {
        return this.f15190c;
    }

    public boolean isIntl() {
        return this.f15196i;
    }

    public boolean isPrintLogDetail() {
        return this.f15194g;
    }

    public void registerCallback(int i, ValueCallback<Pair<Message, Message>> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        List<ValueCallback<Pair<Message, Message>>> list = this.f15201n.get(Integer.valueOf(i));
        if (list == null) {
            list = new LinkedList<>();
            this.f15201n.putIfAbsent(Integer.valueOf(i), list);
        }
        list.add(valueCallback);
    }

    public void setAppid(String str) {
        this.f15188a = str;
    }

    public void setDebug(boolean z) {
        this.f15192e = z;
    }

    public void setEnableSendLog(boolean z) {
        this.f15191d = z;
    }

    public void setEnableWaStat(boolean z) {
        this.f15190c = z;
    }

    public void setIsIntl(boolean z) {
        this.f15196i = z;
    }

    public void setLogEncryptAction(ILogEncryptAction iLogEncryptAction) {
        this.f15200m = iLogEncryptAction;
    }

    public void setPrintLogDetail(boolean z) {
        this.f15194g = z;
    }

    public void setSecret(String str) {
        this.f15189b = str;
    }

    public void setUid(String str) {
        this.f15195h = str;
    }
}
