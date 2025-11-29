package mirror.android.content;

import android.content.BroadcastReceiver;
import android.os.Bundle;
import android.os.IBinder;
import mirror.MethodParams;
import mirror.RefBoolean;
import mirror.RefClass;
import mirror.RefConstructor;
import mirror.RefInt;
import mirror.RefMethod;
import mirror.RefObject;

/* loaded from: classes.dex */
public class BroadcastReceiver {
    public static Class<?> TYPE = android.content.BroadcastReceiver.class;
    public static RefMethod<BroadcastReceiver.PendingResult> getPendingResult;
    @MethodParams({BroadcastReceiver.PendingResult.class})
    public static RefMethod<Void> setPendingResult;

    /* loaded from: classes.dex */
    public static class PendingResult {
        public static Class<?> TYPE = BroadcastReceiver.PendingResult.class;
        @MethodParams({int.class, String.class, Bundle.class, int.class, boolean.class, boolean.class, IBinder.class})
        public static RefConstructor<BroadcastReceiver.PendingResult> ctor;
        public static RefBoolean mAbortBroadcast;
        public static RefBoolean mFinished;
        public static RefBoolean mInitialStickyHint;
        public static RefBoolean mOrderedHint;
        public static RefInt mResultCode;
        public static RefObject<String> mResultData;
        public static RefObject<Bundle> mResultExtras;
        public static RefObject<IBinder> mToken;
        public static RefInt mType;

        static {
            RefClass.load(PendingResult.class, BroadcastReceiver.PendingResult.class);
        }
    }

    /* loaded from: classes.dex */
    public static class PendingResultJBMR1 {
        public static Class<?> TYPE = BroadcastReceiver.PendingResult.class;
        @MethodParams({int.class, String.class, Bundle.class, int.class, boolean.class, boolean.class, IBinder.class, int.class})
        public static RefConstructor<BroadcastReceiver.PendingResult> ctor;
        public static RefBoolean mAbortBroadcast;
        public static RefBoolean mFinished;
        public static RefBoolean mInitialStickyHint;
        public static RefBoolean mOrderedHint;
        public static RefInt mResultCode;
        public static RefObject<String> mResultData;
        public static RefObject<Bundle> mResultExtras;
        public static RefInt mSendingUser;
        public static RefObject<IBinder> mToken;
        public static RefInt mType;

        static {
            RefClass.load(PendingResultJBMR1.class, BroadcastReceiver.PendingResult.class);
        }
    }

    /* loaded from: classes.dex */
    public static class PendingResultMNC {
        public static Class<?> TYPE = BroadcastReceiver.PendingResult.class;
        @MethodParams({int.class, String.class, Bundle.class, int.class, boolean.class, boolean.class, IBinder.class, int.class, int.class})
        public static RefConstructor<BroadcastReceiver.PendingResult> ctor;
        public static RefBoolean mAbortBroadcast;
        public static RefBoolean mFinished;
        public static RefInt mFlags;
        public static RefBoolean mInitialStickyHint;
        public static RefBoolean mOrderedHint;
        public static RefInt mResultCode;
        public static RefObject<String> mResultData;
        public static RefObject<Bundle> mResultExtras;
        public static RefInt mSendingUser;
        public static RefObject<IBinder> mToken;
        public static RefInt mType;

        static {
            RefClass.load(PendingResultMNC.class, BroadcastReceiver.PendingResult.class);
        }
    }

    static {
        RefClass.load(BroadcastReceiver.class, android.content.BroadcastReceiver.class);
    }
}
