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
    private String f15199a;

    /* renamed from: b */
    private String f15200b;

    /* renamed from: h */
    private String f15206h;

    /* renamed from: m */
    private ILogEncryptAction f15211m;
    public Context mAppContext;

    /* renamed from: c */
    private boolean f15201c = true;

    /* renamed from: d */
    private boolean f15202d = true;

    /* renamed from: e */
    private boolean f15203e = false;

    /* renamed from: f */
    private Boolean f15204f = null;

    /* renamed from: g */
    private boolean f15205g = false;

    /* renamed from: i */
    private boolean f15207i = false;
    public long configRefreshDelayMills = 5000;

    /* renamed from: j */
    private long f15208j = 10000;

    /* renamed from: k */
    private long f15209k = 10000;

    /* renamed from: l */
    private Map<String, String> f15210l = new HashMap(5);

    /* renamed from: n */
    private ConcurrentHashMap<Integer, List<ValueCallback<Pair<Message, Message>>>> f15212n = new ConcurrentHashMap<>();

    /* renamed from: o */
    private List<IEfsReporterObserver> f15213o = new ArrayList(5);

    public void addConfigObserver(IEfsReporterObserver iEfsReporterObserver) {
        if (!this.f15213o.contains(iEfsReporterObserver)) {
            this.f15213o.add(iEfsReporterObserver);
        }
    }

    public void addPublicParams(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        HashMap hashMap = new HashMap(this.f15210l);
        hashMap.putAll(map);
        this.f15210l = hashMap;
    }

    public String getAppid() {
        return this.f15199a;
    }

    public List<ValueCallback<Pair<Message, Message>>> getCallback(int i) {
        return (!this.f15212n.containsKey(Integer.valueOf(i)) || this.f15212n.get(Integer.valueOf(i)) == null) ? Collections.emptyList() : this.f15212n.get(Integer.valueOf(i));
    }

    public List<IEfsReporterObserver> getEfsReporterObservers() {
        return this.f15213o;
    }

    public ILogEncryptAction getLogEncryptAction() {
        return this.f15211m;
    }

    public long getLogSendDelayMills() {
        return this.f15208j;
    }

    public long getLogSendIntervalMills() {
        return this.f15209k;
    }

    public Map<String, String> getPublicParamMap() {
        Map<String, String> map = this.f15210l;
        return map == null ? Collections.emptyMap() : map;
    }

    public String getSecret() {
        return this.f15200b;
    }

    public String getUid() {
        return this.f15206h;
    }

    public boolean isDebug() {
        return this.f15203e;
    }

    public boolean isEnableSendLog() {
        return this.f15202d;
    }

    public boolean isEnableWaStat() {
        return this.f15201c;
    }

    public boolean isIntl() {
        return this.f15207i;
    }

    public boolean isPrintLogDetail() {
        return this.f15205g;
    }

    public void registerCallback(int i, ValueCallback<Pair<Message, Message>> valueCallback) {
        if (valueCallback == null) {
            return;
        }
        List<ValueCallback<Pair<Message, Message>>> list = this.f15212n.get(Integer.valueOf(i));
        if (list == null) {
            list = new LinkedList<>();
            this.f15212n.putIfAbsent(Integer.valueOf(i), list);
        }
        list.add(valueCallback);
    }

    public void setAppid(String str) {
        this.f15199a = str;
    }

    public void setDebug(boolean z) {
        this.f15203e = z;
    }

    public void setEnableSendLog(boolean z) {
        this.f15202d = z;
    }

    public void setEnableWaStat(boolean z) {
        this.f15201c = z;
    }

    public void setIsIntl(boolean z) {
        this.f15207i = z;
    }

    public void setLogEncryptAction(ILogEncryptAction iLogEncryptAction) {
        this.f15211m = iLogEncryptAction;
    }

    public void setPrintLogDetail(boolean z) {
        this.f15205g = z;
    }

    public void setSecret(String str) {
        this.f15200b = str;
    }

    public void setUid(String str) {
        this.f15206h = str;
    }
}
