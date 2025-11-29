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
    private String f15372a;

    /* renamed from: b */
    private String f15373b;

    /* renamed from: h */
    private String f15379h;

    /* renamed from: m */
    private ILogEncryptAction f15384m;
    public Context mAppContext;

    /* renamed from: c */
    private boolean f15374c = true;

    /* renamed from: d */
    private boolean f15375d = true;

    /* renamed from: e */
    private boolean f15376e = false;

    /* renamed from: f */
    private Boolean f15377f = null;

    /* renamed from: g */
    private boolean f15378g = false;

    /* renamed from: i */
    private boolean f15380i = false;
    public long configRefreshDelayMills = 5000;

    /* renamed from: j */
    private long f15381j = 10000;

    /* renamed from: k */
    private long f15382k = 10000;

    /* renamed from: l */
    private Map<String, String> f15383l = new HashMap(5);

    /* renamed from: n */
    private ConcurrentHashMap<Integer, List<ValueCallback<Pair<Message, Message>>>> f15385n = new ConcurrentHashMap<>();

    /* renamed from: o */
    private List<IEfsReporterObserver> f15386o = new ArrayList(5);

    public void addConfigObserver(IEfsReporterObserver iEfsReporterObserver) {
        if (!this.f15386o.contains(iEfsReporterObserver)) {
            this.f15386o.add(iEfsReporterObserver);
        }
    }

    public void addPublicParams(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        HashMap hashMap = new HashMap(this.f15383l);
        hashMap.putAll(map);
        this.f15383l = hashMap;
    }

    public String getAppid() {
        return this.f15372a;
    }

    public List<ValueCallback<Pair<Message, Message>>> getCallback(int i) {
        return (!this.f15385n.containsKey(Integer.valueOf(i)) || this.f15385n.get(Integer.valueOf(i)) == null) ? Collections.emptyList() : this.f15385n.get(Integer.valueOf(i));
    }

    public List<IEfsReporterObserver> getEfsReporterObservers() {
        return this.f15386o;
    }

    public ILogEncryptAction getLogEncryptAction() {
        return this.f15384m;
    }

    public long getLogSendDelayMills() {
        return this.f15381j;
    }

    public long getLogSendIntervalMills() {
        return this.f15382k;
    }

    public Map<String, String> getPublicParamMap() {
        Map<String, String> map = this.f15383l;
        return map == null ? Collections.emptyMap() : map;
    }

    public String getSecret() {
        return this.f15373b;
    }

    public String getUid() {
        return this.f15379h;
    }

    public boolean isDebug() {
        return this.f15376e;
    }

    public boolean isEnableSendLog() {
        return this.f15375d;
    }

    public boolean isEnableWaStat() {
        return this.f15374c;
    }

    public boolean isIntl() {
        return this.f15380i;
    }

    public boolean isPrintLogDetail() {
        return this.f15378g;
    }

    public void registerCallback(int i, ValueCallback<Pair<Message, Message>> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        List<ValueCallback<Pair<Message, Message>>> list = this.f15385n.get(Integer.valueOf(i));
        if (list == null) {
            list = new LinkedList<>();
            this.f15385n.putIfAbsent(Integer.valueOf(i), list);
        }
        list.add(valueCallback);
    }

    public void setAppid(String str) {
        this.f15372a = str;
    }

    public void setDebug(boolean z) {
        this.f15376e = z;
    }

    public void setEnableSendLog(boolean z) {
        this.f15375d = z;
    }

    public void setEnableWaStat(boolean z) {
        this.f15374c = z;
    }

    public void setIsIntl(boolean z) {
        this.f15380i = z;
    }

    public void setLogEncryptAction(ILogEncryptAction iLogEncryptAction) {
        this.f15384m = iLogEncryptAction;
    }

    public void setPrintLogDetail(boolean z) {
        this.f15378g = z;
    }

    public void setSecret(String str) {
        this.f15373b = str;
    }

    public void setUid(String str) {
        this.f15379h = str;
    }
}
