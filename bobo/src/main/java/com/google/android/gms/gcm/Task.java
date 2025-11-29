package com.google.android.gms.gcm;

import android.os.Bundle;
import android.os.Parcel;
import android.support.annotation.CallSuper;
import android.support.annotation.RequiresPermission;
import android.support.v4.app.NotificationCompat;
import android.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzbq;

public class Task implements ReflectedParcelable {
    public static final int EXTRAS_LIMIT_BYTES = 10240;
    public static final int NETWORK_STATE_ANY = 2;
    public static final int NETWORK_STATE_CONNECTED = 0;
    public static final int NETWORK_STATE_UNMETERED = 1;
    protected static final long UNINITIALIZED = -1;
    private final Bundle mExtras;
    private final String mTag;
    private final String zzide;
    private final boolean zzidf;
    private final boolean zzidg;
    private final int zzidh;
    private final boolean zzidi;
    private final boolean zzidj;
    private final zzi zzidk;

    public static abstract class Builder {
        protected Bundle extras;
        protected String gcmTaskService;
        protected boolean isPersisted;
        protected int requiredNetworkState;
        protected boolean requiresCharging;
        protected String tag;
        protected boolean updateCurrent;
        protected zzi zzidl = zzi.zzicz;

        public abstract Task build();

        /* access modifiers changed from: protected */
        @CallSuper
        public void checkConditions() {
            zzbq.checkArgument(this.gcmTaskService != null, "Must provide an endpoint for this task by calling setService(ComponentName).");
            GcmNetworkManager.zzhv(this.tag);
            zzi zzi = this.zzidl;
            if (zzi != null) {
                int zzaux = zzi.zzaux();
                if (zzaux == 1 || zzaux == 0) {
                    int zzauy = zzi.zzauy();
                    int zzauz = zzi.zzauz();
                    if (zzaux == 0 && zzauy < 0) {
                        StringBuilder sb = new StringBuilder(52);
                        sb.append("InitialBackoffSeconds can't be negative: ");
                        sb.append(zzauy);
                        throw new IllegalArgumentException(sb.toString());
                    } else if (zzaux == 1 && zzauy < 10) {
                        throw new IllegalArgumentException("RETRY_POLICY_LINEAR must have an initial backoff at least 10 seconds.");
                    } else if (zzauz < zzauy) {
                        int zzauz2 = zzi.zzauz();
                        StringBuilder sb2 = new StringBuilder(77);
                        sb2.append("MaximumBackoffSeconds must be greater than InitialBackoffSeconds: ");
                        sb2.append(zzauz2);
                        throw new IllegalArgumentException(sb2.toString());
                    }
                } else {
                    StringBuilder sb3 = new StringBuilder(45);
                    sb3.append("Must provide a valid RetryPolicy: ");
                    sb3.append(zzaux);
                    throw new IllegalArgumentException(sb3.toString());
                }
            }
            if (this.isPersisted) {
                Task.zzv(this.extras);
            }
        }

        public abstract Builder setExtras(Bundle bundle);

        @RequiresPermission("android.permission.RECEIVE_BOOT_COMPLETED")
        public abstract Builder setPersisted(boolean z);

        public abstract Builder setRequiredNetwork(int i);

        public abstract Builder setRequiresCharging(boolean z);

        public abstract Builder setService(Class<? extends GcmTaskService> cls);

        public abstract Builder setTag(String str);

        public abstract Builder setUpdateCurrent(boolean z);
    }

    @Deprecated
    Task(Parcel parcel) {
        Log.e("Task", "Constructing a Task object using a parcel.");
        this.zzide = parcel.readString();
        this.mTag = parcel.readString();
        boolean z = true;
        this.zzidf = parcel.readInt() == 1;
        this.zzidg = parcel.readInt() != 1 ? false : z;
        this.zzidh = 2;
        this.zzidi = false;
        this.zzidj = false;
        this.zzidk = zzi.zzicz;
        this.mExtras = null;
    }

    Task(Builder builder) {
        this.zzide = builder.gcmTaskService;
        this.mTag = builder.tag;
        this.zzidf = builder.updateCurrent;
        this.zzidg = builder.isPersisted;
        this.zzidh = builder.requiredNetworkState;
        this.zzidi = builder.requiresCharging;
        this.zzidj = false;
        this.mExtras = builder.extras;
        this.zzidk = builder.zzidl != null ? builder.zzidl : zzi.zzicz;
    }

    public static void zzv(Bundle bundle) {
        if (bundle != null) {
            Parcel obtain = Parcel.obtain();
            bundle.writeToParcel(obtain, 0);
            int dataSize = obtain.dataSize();
            obtain.recycle();
            if (dataSize <= 10240) {
                for (String str : bundle.keySet()) {
                    Object obj = bundle.get(str);
                    if (!((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof String) || (obj instanceof Boolean))) {
                        if (obj instanceof Bundle) {
                            zzv((Bundle) obj);
                        } else {
                            throw new IllegalArgumentException("Only the following extra parameter types are supported: Integer, Long, Double, String, Boolean, and nested Bundles with the same restrictions.");
                        }
                    }
                }
                return;
            }
            StringBuilder sb = new StringBuilder("Extras exceeding maximum size(10240 bytes): ".length() + 11);
            sb.append("Extras exceeding maximum size(10240 bytes): ");
            sb.append(dataSize);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public int describeContents() {
        return 0;
    }

    public Bundle getExtras() {
        return this.mExtras;
    }

    public int getRequiredNetwork() {
        return this.zzidh;
    }

    public boolean getRequiresCharging() {
        return this.zzidi;
    }

    public String getServiceName() {
        return this.zzide;
    }

    public String getTag() {
        return this.mTag;
    }

    public boolean isPersisted() {
        return this.zzidg;
    }

    public boolean isUpdateCurrent() {
        return this.zzidf;
    }

    public void toBundle(Bundle bundle) {
        bundle.putString("tag", this.mTag);
        bundle.putBoolean("update_current", this.zzidf);
        bundle.putBoolean("persisted", this.zzidg);
        bundle.putString(NotificationCompat.CATEGORY_SERVICE, this.zzide);
        bundle.putInt("requiredNetwork", this.zzidh);
        bundle.putBoolean("requiresCharging", this.zzidi);
        bundle.putBoolean("requiresIdle", false);
        bundle.putBundle("retryStrategy", this.zzidk.zzu(new Bundle()));
        bundle.putBundle("extras", this.mExtras);
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.zzide);
        parcel.writeString(this.mTag);
        parcel.writeInt(this.zzidf ? 1 : 0);
        parcel.writeInt(this.zzidg ? 1 : 0);
    }
}
