package com.google.firebase.heartbeatinfo;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.Dependency;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;

/* loaded from: classes2.dex */
public class DefaultHeartBeatInfo implements HeartBeatInfo {

    /* renamed from: a */
    public HeartBeatInfoStorage f27502a;

    public DefaultHeartBeatInfo(Context context) {
        this.f27502a = HeartBeatInfoStorage.m15605a(context);
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatInfo
    @NonNull
    /* renamed from: a */
    public HeartBeatInfo.HeartBeat mo15608a(@NonNull String str) {
        long currentTimeMillis = System.currentTimeMillis();
        boolean a = this.f27502a.m15604a(str, currentTimeMillis);
        boolean a2 = this.f27502a.m15606a(currentTimeMillis);
        if (a && a2) {
            return HeartBeatInfo.HeartBeat.COMBINED;
        }
        if (a2) {
            return HeartBeatInfo.HeartBeat.GLOBAL;
        }
        if (a) {
            return HeartBeatInfo.HeartBeat.SDK;
        }
        return HeartBeatInfo.HeartBeat.NONE;
    }

    @NonNull
    /* renamed from: a */
    public static Component<HeartBeatInfo> m15611a() {
        return Component.m16630a(HeartBeatInfo.class).m16610a(Dependency.m16577b(Context.class)).m16611a(DefaultHeartBeatInfo$$Lambda$1.m15609a()).m16614a();
    }

    /* renamed from: a */
    public static /* synthetic */ HeartBeatInfo m15610a(ComponentContainer componentContainer) {
        return new DefaultHeartBeatInfo((Context) componentContainer.mo16564a(Context.class));
    }
}
