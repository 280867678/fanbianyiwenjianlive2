package tencent.p276i4;

import com.google.auto.value.AutoValue;

@AutoValue
/* renamed from: tencent.i4.p */
/* loaded from: classes.dex */
public abstract class ClientInfo {

    /* compiled from: ClientInfo.java */
    /* renamed from: tencent.i4.p$a */
    /* loaded from: classes.dex */
    public enum EnumC2367a {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);
        
        private final int value;

        EnumC2367a(int i) {
            this.value = i;
        }
    }

    /* renamed from: a */
    public abstract AndroidClientInfo mo8186a();

    /* renamed from: b */
    public abstract EnumC2367a mo8185b();
}
