package com.google.android.exoplayer2.scheduler;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class Requirements implements Parcelable {
    public static final Parcelable.Creator<Requirements> CREATOR = new Parcelable.Creator<Requirements>() { // from class: com.google.android.exoplayer2.scheduler.Requirements.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Requirements createFromParcel(Parcel parcel) {
            return new Requirements(parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Requirements[] newArray(int i) {
            return new Requirements[i];
        }
    };

    /* renamed from: a */
    public final int f16488a;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface RequirementFlags {
    }

    public Requirements(int i) {
        this.f16488a = (i & 2) != 0 ? i | 1 : i;
    }

    /* renamed from: a */
    public int m28305a() {
        return this.f16488a;
    }

    /* renamed from: b */
    public boolean m28302b() {
        return (this.f16488a & 8) != 0;
    }

    /* renamed from: c */
    public final int m28301c(Context context) {
        if (!m28295l()) {
            return 0;
        }
        Object systemService = context.getSystemService("connectivity");
        Assertions.m25717a(systemService);
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected() || !m28303a(connectivityManager)) {
            return this.f16488a & 3;
        }
        return (!m28293n() || !connectivityManager.isActiveNetworkMetered()) ? 0 : 2;
    }

    /* renamed from: d */
    public int m28300d(Context context) {
        int c = m28301c(context);
        if (m28302b() && !m28299e(context)) {
            c |= 8;
        }
        if (m28296k() && !m28298f(context)) {
            c |= 4;
        }
        return (!m28294m() || m28297g(context)) ? c : c | 16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public final boolean m28299e(Context context) {
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return false;
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && Requirements.class == obj.getClass() && this.f16488a == ((Requirements) obj).f16488a;
    }

    /* renamed from: f */
    public final boolean m28298f(Context context) {
        Object systemService = context.getSystemService("power");
        Assertions.m25717a(systemService);
        PowerManager powerManager = (PowerManager) systemService;
        int i = Util.f19577a;
        if (i >= 23) {
            return powerManager.isDeviceIdleMode();
        }
        if (i >= 20) {
            if (!powerManager.isInteractive()) {
                return true;
            }
        } else if (!powerManager.isScreenOn()) {
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public final boolean m28297g(Context context) {
        return context.registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) == null;
    }

    public int hashCode() {
        return this.f16488a;
    }

    /* renamed from: k */
    public boolean m28296k() {
        return (this.f16488a & 4) != 0;
    }

    /* renamed from: l */
    public boolean m28295l() {
        return (this.f16488a & 1) != 0;
    }

    /* renamed from: m */
    public boolean m28294m() {
        return (this.f16488a & 16) != 0;
    }

    /* renamed from: n */
    public boolean m28293n() {
        return (this.f16488a & 2) != 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f16488a);
    }

    /* renamed from: a */
    public Requirements m28304a(int i) {
        int i2 = this.f16488a;
        int i3 = i & i2;
        return i3 == i2 ? this : new Requirements(i3);
    }

    /* renamed from: a */
    public static boolean m28303a(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities;
        if (Util.f19577a < 24) {
            return true;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        return (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(16)) ? false : true;
    }
}
