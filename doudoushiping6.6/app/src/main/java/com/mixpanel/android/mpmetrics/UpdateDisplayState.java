package com.mixpanel.android.mpmetrics;

import android.annotation.TargetApi;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.mixpanel.android.util.C8435f;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

@TargetApi(16)
/* loaded from: classes3.dex */
public class UpdateDisplayState implements Parcelable {
    public static final Parcelable.Creator<UpdateDisplayState> CREATOR = new Parcelable.Creator<UpdateDisplayState>() { // from class: com.mixpanel.android.mpmetrics.UpdateDisplayState.1
        /* renamed from: a */
        public UpdateDisplayState createFromParcel(Parcel parcel) {
            Bundle bundle = new Bundle(UpdateDisplayState.class.getClassLoader());
            bundle.readFromParcel(parcel);
            return new UpdateDisplayState(bundle);
        }

        /* renamed from: a */
        public UpdateDisplayState[] newArray(int i) {
            return new UpdateDisplayState[i];
        }
    };

    /* renamed from: d */
    private static final ReentrantLock f26876d = new ReentrantLock();

    /* renamed from: e */
    private static long f26877e = -1;

    /* renamed from: f */
    private static UpdateDisplayState f26878f = null;

    /* renamed from: g */
    private static int f26879g = 0;

    /* renamed from: h */
    private static int f26880h = -1;

    /* renamed from: i */
    private static final String f26881i = "MixpanelAPI.UpDisplSt";

    /* renamed from: j */
    private static final long f26882j = 43200000;

    /* renamed from: k */
    private static final String f26883k = "com.mixpanel.android.mpmetrics.UpdateDisplayState.DISTINCT_ID_BUNDLE_KEY";

    /* renamed from: l */
    private static final String f26884l = "com.mixpanel.android.mpmetrics.UpdateDisplayState.TOKEN_BUNDLE_KEY";

    /* renamed from: m */
    private static final String f26885m = "com.mixpanel.android.mpmetrics.UpdateDisplayState.DISPLAYSTATE_BUNDLE_KEY";

    /* renamed from: a */
    private final String f26886a;

    /* renamed from: b */
    private final String f26887b;

    /* renamed from: c */
    private final DisplayState f26888c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* loaded from: classes3.dex */
    public static abstract class DisplayState implements Parcelable {
        public static final Parcelable.Creator<DisplayState> CREATOR = new Parcelable.Creator<DisplayState>() { // from class: com.mixpanel.android.mpmetrics.UpdateDisplayState.DisplayState.1
            /* renamed from: a */
            public DisplayState createFromParcel(Parcel parcel) {
                Bundle bundle = new Bundle(DisplayState.class.getClassLoader());
                bundle.readFromParcel(parcel);
                String string = bundle.getString(DisplayState.f26890a);
                Bundle bundle2 = bundle.getBundle(DisplayState.f26891b);
                if (InAppNotificationState.f26892c.equals(string)) {
                    return new InAppNotificationState(bundle2);
                }
                throw new RuntimeException("Unrecognized display state type " + string);
            }

            /* renamed from: a */
            public DisplayState[] newArray(int i) {
                return new DisplayState[i];
            }
        };

        /* renamed from: a */
        public static final String f26890a = "com.mixpanel.android.mpmetrics.UpdateDisplayState.DisplayState.STATE_TYPE_KEY";

        /* renamed from: b */
        public static final String f26891b = "com.mixpanel.android.mpmetrics.UpdateDisplayState.DisplayState.STATE_IMPL_KEY";

        /* renamed from: a */
        public abstract String mo42888a();

        private DisplayState() {
        }

        /* loaded from: classes3.dex */
        public static final class InAppNotificationState extends DisplayState {

            /* renamed from: c */
            public static final String f26892c = "InAppNotificationState";

            /* renamed from: d */
            private final InAppNotification f26895d;

            /* renamed from: e */
            private final int f26896e;
            public static final Parcelable.Creator<InAppNotificationState> CREATOR = new Parcelable.Creator<InAppNotificationState>() { // from class: com.mixpanel.android.mpmetrics.UpdateDisplayState.DisplayState.InAppNotificationState.1
                /* renamed from: a */
                public InAppNotificationState createFromParcel(Parcel parcel) {
                    Bundle bundle = new Bundle(InAppNotificationState.class.getClassLoader());
                    bundle.readFromParcel(parcel);
                    return new InAppNotificationState(bundle);
                }

                /* renamed from: a */
                public InAppNotificationState[] newArray(int i) {
                    return new InAppNotificationState[i];
                }
            };

            /* renamed from: f */
            private static String f26893f = "com.com.mixpanel.android.mpmetrics.UpdateDisplayState.InAppNotificationState.INAPP_KEY";

            /* renamed from: g */
            private static String f26894g = "com.com.mixpanel.android.mpmetrics.UpdateDisplayState.InAppNotificationState.HIGHLIGHT_KEY";

            @Override // com.mixpanel.android.mpmetrics.UpdateDisplayState.DisplayState
            /* renamed from: a */
            public String mo42888a() {
                return f26892c;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public InAppNotificationState(InAppNotification inAppNotification, int i) {
                super();
                this.f26895d = inAppNotification;
                this.f26896e = i;
            }

            /* renamed from: b */
            public int m42887b() {
                return this.f26896e;
            }

            /* renamed from: c */
            public InAppNotification m42886c() {
                return this.f26895d;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                Bundle bundle = new Bundle();
                bundle.putParcelable(f26893f, this.f26895d);
                bundle.putInt(f26894g, this.f26896e);
                parcel.writeBundle(bundle);
            }

            private InAppNotificationState(Bundle bundle) {
                super();
                this.f26895d = (InAppNotification) bundle.getParcelable(f26893f);
                this.f26896e = bundle.getInt(f26894g);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class AnswerMap implements Parcelable {
        public static final Parcelable.Creator<AnswerMap> CREATOR = new Parcelable.Creator<AnswerMap>() { // from class: com.mixpanel.android.mpmetrics.UpdateDisplayState.AnswerMap.1
            /* renamed from: a */
            public AnswerMap createFromParcel(Parcel parcel) {
                Bundle bundle = new Bundle(AnswerMap.class.getClassLoader());
                AnswerMap answerMap = new AnswerMap();
                bundle.readFromParcel(parcel);
                for (String str : bundle.keySet()) {
                    answerMap.m42893a(Integer.valueOf(str), bundle.getString(str));
                }
                return answerMap;
            }

            /* renamed from: a */
            public AnswerMap[] newArray(int i) {
                return new AnswerMap[i];
            }
        };

        /* renamed from: a */
        private final HashMap<Integer, String> f26889a = new HashMap<>();

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: a */
        public void m42893a(Integer num, String str) {
            this.f26889a.put(num, str);
        }

        /* renamed from: a */
        public String m42894a(Integer num) {
            return this.f26889a.get(num);
        }

        /* renamed from: a */
        public boolean m42895a(AnswerMap answerMap) {
            return this.f26889a.equals(answerMap.f26889a);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            Bundle bundle = new Bundle();
            for (Map.Entry<Integer, String> entry : this.f26889a.entrySet()) {
                bundle.putString(Integer.toString(entry.getKey().intValue()), entry.getValue());
            }
            parcel.writeBundle(bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ReentrantLock m42905a() {
        return f26876d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m42902b() {
        if (f26876d.isHeldByCurrentThread()) {
            long currentTimeMillis = System.currentTimeMillis() - f26877e;
            if (f26879g > 0 && currentTimeMillis > f26882j) {
                C8435f.m42389c(f26881i, "UpdateDisplayState set long, long ago, without showing. Update state will be cleared.");
                f26878f = null;
            }
            return f26878f != null;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m42903a(DisplayState displayState, String str, String str2) {
        if (!f26876d.isHeldByCurrentThread()) {
            throw new AssertionError();
        } else if (!m42902b()) {
            f26877e = System.currentTimeMillis();
            f26878f = new UpdateDisplayState(displayState, str, str2);
            f26879g++;
            return f26879g;
        } else {
            C8435f.m42394a(f26881i, "Already showing (or cooking) a Mixpanel update, declining to show another.");
            return -1;
        }
    }

    /* renamed from: a */
    public static void m42904a(int i) {
        f26876d.lock();
        try {
            if (i == f26880h) {
                f26880h = -1;
                f26878f = null;
            }
        } finally {
            f26876d.unlock();
        }
    }

    /* renamed from: b */
    public static UpdateDisplayState m42901b(int i) {
        f26876d.lock();
        try {
            if ((f26880h <= 0 || f26880h == i) && f26878f != null) {
                f26877e = System.currentTimeMillis();
                f26880h = i;
                return f26878f;
            }
            return null;
        } finally {
            f26876d.unlock();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Bundle bundle = new Bundle();
        bundle.putString(f26883k, this.f26886a);
        bundle.putString(f26884l, this.f26887b);
        bundle.putParcelable(f26885m, this.f26888c);
        parcel.writeBundle(bundle);
    }

    /* renamed from: c */
    public DisplayState m42900c() {
        return this.f26888c;
    }

    /* renamed from: d */
    public String m42899d() {
        return this.f26886a;
    }

    /* renamed from: e */
    public String m42898e() {
        return this.f26887b;
    }

    UpdateDisplayState(DisplayState displayState, String str, String str2) {
        this.f26886a = str;
        this.f26887b = str2;
        this.f26888c = displayState;
    }

    private UpdateDisplayState(Bundle bundle) {
        this.f26886a = bundle.getString(f26883k);
        this.f26887b = bundle.getString(f26884l);
        this.f26888c = (DisplayState) bundle.getParcelable(f26885m);
    }
}
