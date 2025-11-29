package tencent.p465o7;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
import tencent.p341k7.AbstractC2846a;
import tv.danmaku.ijk.media.exo2.C7298R;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.y0 */
/* loaded from: classes.dex */
public abstract class AbstractBinderC4026y0 extends BinderC3862n0 implements AbstractC4040z0 {
    public AbstractBinderC4026y0() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static AbstractC4040z0 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return queryLocalInterface instanceof AbstractC4040z0 ? (AbstractC4040z0) queryLocalInterface : new C4012x0(iBinder);
    }

    @Override // tencent.p465o7.BinderC3862n0
    /* renamed from: A */
    public final boolean mo3975A(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z = false;
        AbstractC3698c1 c1Var = null;
        AbstractC3698c1 c1Var2 = null;
        AbstractC3698c1 c1Var3 = null;
        AbstractC3743f1 f1Var = null;
        AbstractC3743f1 f1Var2 = null;
        AbstractC3743f1 f1Var3 = null;
        AbstractC3698c1 c1Var4 = null;
        AbstractC3698c1 c1Var5 = null;
        AbstractC3698c1 c1Var6 = null;
        AbstractC3698c1 c1Var7 = null;
        AbstractC3698c1 c1Var8 = null;
        AbstractC3698c1 c1Var9 = null;
        AbstractC3773h1 h1Var = null;
        AbstractC3698c1 c1Var10 = null;
        AbstractC3698c1 c1Var11 = null;
        AbstractC3698c1 c1Var12 = null;
        AbstractC3698c1 c1Var13 = null;
        AbstractC3698c1 c1Var14 = null;
        switch (i) {
            case 1:
                long readLong = parcel.readLong();
                C3877o0.m5824b(parcel);
                initialize(AbstractC2846a.AbstractBinderC2847a.m7447B(parcel.readStrongBinder()), (C3788i1) C3877o0.m5825a(parcel, C3788i1.CREATOR), readLong);
                break;
            case 2:
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                Bundle bundle = (Bundle) C3877o0.m5825a(parcel, Bundle.CREATOR);
                boolean z2 = parcel.readInt() != 0;
                boolean z3 = parcel.readInt() != 0;
                long readLong2 = parcel.readLong();
                C3877o0.m5824b(parcel);
                logEvent(readString, readString2, bundle, z2, z3, readLong2);
                break;
            case 3:
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                Bundle bundle2 = (Bundle) C3877o0.m5825a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1Var = queryLocalInterface instanceof AbstractC3698c1 ? (AbstractC3698c1) queryLocalInterface : new C3668a1(readStrongBinder);
                }
                long readLong3 = parcel.readLong();
                C3877o0.m5824b(parcel);
                logEventAndBundle(readString3, readString4, bundle2, c1Var, readLong3);
                break;
            case 4:
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                AbstractC2846a B = AbstractC2846a.AbstractBinderC2847a.m7447B(parcel.readStrongBinder());
                ClassLoader classLoader = C3877o0.f15963a;
                boolean z4 = parcel.readInt() != 0;
                long readLong4 = parcel.readLong();
                C3877o0.m5824b(parcel);
                setUserProperty(readString5, readString6, B, z4, readLong4);
                break;
            case 5:
                String readString7 = parcel.readString();
                String readString8 = parcel.readString();
                ClassLoader classLoader2 = C3877o0.f15963a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1Var14 = queryLocalInterface2 instanceof AbstractC3698c1 ? (AbstractC3698c1) queryLocalInterface2 : new C3668a1(readStrongBinder2);
                }
                C3877o0.m5824b(parcel);
                getUserProperties(readString7, readString8, z, c1Var14);
                break;
            case 6:
                String readString9 = parcel.readString();
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1Var13 = queryLocalInterface3 instanceof AbstractC3698c1 ? (AbstractC3698c1) queryLocalInterface3 : new C3668a1(readStrongBinder3);
                }
                C3877o0.m5824b(parcel);
                getMaxUserProperties(readString9, c1Var13);
                break;
            case 7:
                String readString10 = parcel.readString();
                long readLong5 = parcel.readLong();
                C3877o0.m5824b(parcel);
                setUserId(readString10, readLong5);
                break;
            case 8:
                long readLong6 = parcel.readLong();
                C3877o0.m5824b(parcel);
                setConditionalUserProperty((Bundle) C3877o0.m5825a(parcel, Bundle.CREATOR), readLong6);
                break;
            case 9:
                C3877o0.m5824b(parcel);
                clearConditionalUserProperty(parcel.readString(), parcel.readString(), (Bundle) C3877o0.m5825a(parcel, Bundle.CREATOR));
                break;
            case 10:
                String readString11 = parcel.readString();
                String readString12 = parcel.readString();
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1Var12 = queryLocalInterface4 instanceof AbstractC3698c1 ? (AbstractC3698c1) queryLocalInterface4 : new C3668a1(readStrongBinder4);
                }
                C3877o0.m5824b(parcel);
                getConditionalUserProperties(readString11, readString12, c1Var12);
                break;
            case 11:
                ClassLoader classLoader3 = C3877o0.f15963a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                long readLong7 = parcel.readLong();
                C3877o0.m5824b(parcel);
                setMeasurementEnabled(z, readLong7);
                break;
            case 12:
                long readLong8 = parcel.readLong();
                C3877o0.m5824b(parcel);
                resetAnalyticsData(readLong8);
                break;
            case 13:
                long readLong9 = parcel.readLong();
                C3877o0.m5824b(parcel);
                setMinimumSessionDuration(readLong9);
                break;
            case 14:
                long readLong10 = parcel.readLong();
                C3877o0.m5824b(parcel);
                setSessionTimeoutDuration(readLong10);
                break;
            case 15:
                AbstractC2846a B2 = AbstractC2846a.AbstractBinderC2847a.m7447B(parcel.readStrongBinder());
                String readString13 = parcel.readString();
                String readString14 = parcel.readString();
                long readLong11 = parcel.readLong();
                C3877o0.m5824b(parcel);
                setCurrentScreen(B2, readString13, readString14, readLong11);
                break;
            case 16:
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1Var11 = queryLocalInterface5 instanceof AbstractC3698c1 ? (AbstractC3698c1) queryLocalInterface5 : new C3668a1(readStrongBinder5);
                }
                C3877o0.m5824b(parcel);
                getCurrentScreenName(c1Var11);
                break;
            case 17:
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1Var10 = queryLocalInterface6 instanceof AbstractC3698c1 ? (AbstractC3698c1) queryLocalInterface6 : new C3668a1(readStrongBinder6);
                }
                C3877o0.m5824b(parcel);
                getCurrentScreenClass(c1Var10);
                break;
            case 18:
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    h1Var = queryLocalInterface7 instanceof AbstractC3773h1 ? (AbstractC3773h1) queryLocalInterface7 : new C3758g1(readStrongBinder7);
                }
                C3877o0.m5824b(parcel);
                setInstanceIdProvider(h1Var);
                break;
            case 19:
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1Var9 = queryLocalInterface8 instanceof AbstractC3698c1 ? (AbstractC3698c1) queryLocalInterface8 : new C3668a1(readStrongBinder8);
                }
                C3877o0.m5824b(parcel);
                getCachedAppInstanceId(c1Var9);
                break;
            case 20:
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1Var8 = queryLocalInterface9 instanceof AbstractC3698c1 ? (AbstractC3698c1) queryLocalInterface9 : new C3668a1(readStrongBinder9);
                }
                C3877o0.m5824b(parcel);
                getAppInstanceId(c1Var8);
                break;
            case 21:
                IBinder readStrongBinder10 = parcel.readStrongBinder();
                if (readStrongBinder10 != null) {
                    IInterface queryLocalInterface10 = readStrongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1Var7 = queryLocalInterface10 instanceof AbstractC3698c1 ? (AbstractC3698c1) queryLocalInterface10 : new C3668a1(readStrongBinder10);
                }
                C3877o0.m5824b(parcel);
                getGmpAppId(c1Var7);
                break;
            case 22:
                IBinder readStrongBinder11 = parcel.readStrongBinder();
                if (readStrongBinder11 != null) {
                    IInterface queryLocalInterface11 = readStrongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1Var6 = queryLocalInterface11 instanceof AbstractC3698c1 ? (AbstractC3698c1) queryLocalInterface11 : new C3668a1(readStrongBinder11);
                }
                C3877o0.m5824b(parcel);
                generateEventId(c1Var6);
                break;
            case 23:
                String readString15 = parcel.readString();
                long readLong12 = parcel.readLong();
                C3877o0.m5824b(parcel);
                beginAdUnitExposure(readString15, readLong12);
                break;
            case 24:
                String readString16 = parcel.readString();
                long readLong13 = parcel.readLong();
                C3877o0.m5824b(parcel);
                endAdUnitExposure(readString16, readLong13);
                break;
            case 25:
                AbstractC2846a B3 = AbstractC2846a.AbstractBinderC2847a.m7447B(parcel.readStrongBinder());
                long readLong14 = parcel.readLong();
                C3877o0.m5824b(parcel);
                onActivityStarted(B3, readLong14);
                break;
            case 26:
                AbstractC2846a B4 = AbstractC2846a.AbstractBinderC2847a.m7447B(parcel.readStrongBinder());
                long readLong15 = parcel.readLong();
                C3877o0.m5824b(parcel);
                onActivityStopped(B4, readLong15);
                break;
            case 27:
                long readLong16 = parcel.readLong();
                C3877o0.m5824b(parcel);
                onActivityCreated(AbstractC2846a.AbstractBinderC2847a.m7447B(parcel.readStrongBinder()), (Bundle) C3877o0.m5825a(parcel, Bundle.CREATOR), readLong16);
                break;
            case 28:
                AbstractC2846a B5 = AbstractC2846a.AbstractBinderC2847a.m7447B(parcel.readStrongBinder());
                long readLong17 = parcel.readLong();
                C3877o0.m5824b(parcel);
                onActivityDestroyed(B5, readLong17);
                break;
            case 29:
                AbstractC2846a B6 = AbstractC2846a.AbstractBinderC2847a.m7447B(parcel.readStrongBinder());
                long readLong18 = parcel.readLong();
                C3877o0.m5824b(parcel);
                onActivityPaused(B6, readLong18);
                break;
            case 30:
                AbstractC2846a B7 = AbstractC2846a.AbstractBinderC2847a.m7447B(parcel.readStrongBinder());
                long readLong19 = parcel.readLong();
                C3877o0.m5824b(parcel);
                onActivityResumed(B7, readLong19);
                break;
            case 31:
                AbstractC2846a B8 = AbstractC2846a.AbstractBinderC2847a.m7447B(parcel.readStrongBinder());
                IBinder readStrongBinder12 = parcel.readStrongBinder();
                if (readStrongBinder12 != null) {
                    IInterface queryLocalInterface12 = readStrongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1Var5 = queryLocalInterface12 instanceof AbstractC3698c1 ? (AbstractC3698c1) queryLocalInterface12 : new C3668a1(readStrongBinder12);
                }
                long readLong20 = parcel.readLong();
                C3877o0.m5824b(parcel);
                onActivitySaveInstanceState(B8, c1Var5, readLong20);
                break;
            case 32:
                Bundle bundle3 = (Bundle) C3877o0.m5825a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder13 = parcel.readStrongBinder();
                if (readStrongBinder13 != null) {
                    IInterface queryLocalInterface13 = readStrongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1Var4 = queryLocalInterface13 instanceof AbstractC3698c1 ? (AbstractC3698c1) queryLocalInterface13 : new C3668a1(readStrongBinder13);
                }
                long readLong21 = parcel.readLong();
                C3877o0.m5824b(parcel);
                performAction(bundle3, c1Var4, readLong21);
                break;
            case C7298R.styleable.StyledPlayerView_unplayed_color /* 33 */:
                int readInt = parcel.readInt();
                String readString17 = parcel.readString();
                AbstractC2846a B9 = AbstractC2846a.AbstractBinderC2847a.m7447B(parcel.readStrongBinder());
                AbstractC2846a B10 = AbstractC2846a.AbstractBinderC2847a.m7447B(parcel.readStrongBinder());
                AbstractC2846a B11 = AbstractC2846a.AbstractBinderC2847a.m7447B(parcel.readStrongBinder());
                C3877o0.m5824b(parcel);
                logHealthData(readInt, readString17, B9, B10, B11);
                break;
            case C7298R.styleable.StyledPlayerView_use_artwork /* 34 */:
                IBinder readStrongBinder14 = parcel.readStrongBinder();
                if (readStrongBinder14 != null) {
                    IInterface queryLocalInterface14 = readStrongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    f1Var3 = queryLocalInterface14 instanceof AbstractC3743f1 ? (AbstractC3743f1) queryLocalInterface14 : new C3713d1(readStrongBinder14);
                }
                C3877o0.m5824b(parcel);
                setEventInterceptor(f1Var3);
                break;
            case C7298R.styleable.StyledPlayerView_use_controller /* 35 */:
                IBinder readStrongBinder15 = parcel.readStrongBinder();
                if (readStrongBinder15 != null) {
                    IInterface queryLocalInterface15 = readStrongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    f1Var2 = queryLocalInterface15 instanceof AbstractC3743f1 ? (AbstractC3743f1) queryLocalInterface15 : new C3713d1(readStrongBinder15);
                }
                C3877o0.m5824b(parcel);
                registerOnMeasurementEventListener(f1Var2);
                break;
            case 36:
                IBinder readStrongBinder16 = parcel.readStrongBinder();
                if (readStrongBinder16 != null) {
                    IInterface queryLocalInterface16 = readStrongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    f1Var = queryLocalInterface16 instanceof AbstractC3743f1 ? (AbstractC3743f1) queryLocalInterface16 : new C3713d1(readStrongBinder16);
                }
                C3877o0.m5824b(parcel);
                unregisterOnMeasurementEventListener(f1Var);
                break;
            case 37:
                HashMap readHashMap = parcel.readHashMap(C3877o0.f15963a);
                C3877o0.m5824b(parcel);
                initForTests(readHashMap);
                break;
            case 38:
                IBinder readStrongBinder17 = parcel.readStrongBinder();
                if (readStrongBinder17 != null) {
                    IInterface queryLocalInterface17 = readStrongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1Var3 = queryLocalInterface17 instanceof AbstractC3698c1 ? (AbstractC3698c1) queryLocalInterface17 : new C3668a1(readStrongBinder17);
                }
                int readInt2 = parcel.readInt();
                C3877o0.m5824b(parcel);
                getTestFlag(c1Var3, readInt2);
                break;
            case 39:
                ClassLoader classLoader4 = C3877o0.f15963a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                C3877o0.m5824b(parcel);
                setDataCollectionEnabled(z);
                break;
            case 40:
                IBinder readStrongBinder18 = parcel.readStrongBinder();
                if (readStrongBinder18 != null) {
                    IInterface queryLocalInterface18 = readStrongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c1Var2 = queryLocalInterface18 instanceof AbstractC3698c1 ? (AbstractC3698c1) queryLocalInterface18 : new C3668a1(readStrongBinder18);
                }
                C3877o0.m5824b(parcel);
                isDataCollectionEnabled(c1Var2);
                break;
            case 41:
            default:
                return false;
            case 42:
                C3877o0.m5824b(parcel);
                setDefaultEventParameters((Bundle) C3877o0.m5825a(parcel, Bundle.CREATOR));
                break;
            case 43:
                long readLong22 = parcel.readLong();
                C3877o0.m5824b(parcel);
                clearMeasurementEnabled(readLong22);
                break;
            case IjkMediaMeta.FF_PROFILE_H264_CAVLC_444 /* 44 */:
                long readLong23 = parcel.readLong();
                C3877o0.m5824b(parcel);
                setConsent((Bundle) C3877o0.m5825a(parcel, Bundle.CREATOR), readLong23);
                break;
            case 45:
                long readLong24 = parcel.readLong();
                C3877o0.m5824b(parcel);
                setConsentThirdParty((Bundle) C3877o0.m5825a(parcel, Bundle.CREATOR), readLong24);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
