package com.bytedance.sdk.openadsdk.a;

import android.app.Application;
import android.os.Bundle;
import com.bytedance.sdk.openadsdk.TTAdBridge;
import com.bytedance.sdk.openadsdk.TTAdEvent;
import com.bytedance.sdk.openadsdk.a.a;
import java.util.Map;

/* compiled from: CommonBridge.java */
/* loaded from: classes7.dex */
public class b implements TTAdBridge {

    /* renamed from: a  reason: collision with root package name */
    private static volatile b f1058a;

    /* renamed from: b  reason: collision with root package name */
    private a f1059b = new a();

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public String call(int i, Bundle bundle) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public <T> T getObj(Class<T> cls) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public <T> T getObj(Class<T> cls, int i, Map<String, Object> map) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public void init(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public void removeObj(Object obj) {
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public void setObj(Object obj) {
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public void unsubscribe(TTAdEvent tTAdEvent) {
    }

    private b() {
    }

    public static final b a() {
        if (f1058a == null) {
            synchronized (b.class) {
                if (f1058a == null) {
                    f1058a = new b();
                }
            }
        }
        return f1058a;
    }

    public Application.ActivityLifecycleCallbacks b() {
        return this.f1059b;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public <T> T callMethod(Class<T> cls, int i, Map<String, Object> map) {
        if (i != 2) {
            return null;
        }
        return (T) this.f1059b.a();
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public void subscribe(final TTAdEvent tTAdEvent) {
        this.f1059b.a(new a.AbstractC0024a() { // from class: com.bytedance.sdk.openadsdk.a.b.1
            @Override // com.bytedance.sdk.openadsdk.a.a.AbstractC0024a
            public void a() {
                tTAdEvent.onEvent(0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.a.a.AbstractC0024a
            public void b() {
                tTAdEvent.onEvent(1, null);
            }
        });
    }
}
