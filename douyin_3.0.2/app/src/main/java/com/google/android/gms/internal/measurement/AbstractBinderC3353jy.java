package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.AbstractC2989d;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.jy */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3353jy extends BinderC3101ba implements AbstractC3381kz {
    public AbstractBinderC3353jy() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static AbstractC3381kz asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        if (queryLocalInterface instanceof AbstractC3381kz) {
            return (AbstractC3381kz) queryLocalInterface;
        }
        return new C3410ma(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.BinderC3101ba
    /* renamed from: a */
    protected final boolean mo16481a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        C3411mb mbVar;
        AbstractC3408lz lzVar = null;
        AbstractC3408lz lzVar2 = null;
        AbstractC3408lz lzVar3 = null;
        AbstractC3414me meVar = null;
        AbstractC3414me meVar2 = null;
        AbstractC3414me meVar3 = null;
        AbstractC3408lz lzVar4 = null;
        AbstractC3408lz lzVar5 = null;
        AbstractC3408lz lzVar6 = null;
        AbstractC3408lz lzVar7 = null;
        AbstractC3408lz lzVar8 = null;
        AbstractC3408lz lzVar9 = null;
        AbstractC3415mf mfVar = null;
        AbstractC3408lz lzVar10 = null;
        AbstractC3408lz lzVar11 = null;
        AbstractC3408lz lzVar12 = null;
        AbstractC3408lz lzVar13 = null;
        switch (i) {
            case 1:
                initialize(AbstractC2989d.AbstractBinderC2990a.m18350a(parcel.readStrongBinder()), (zzv) C3069ab.m18224a(parcel, zzv.CREATOR), parcel.readLong());
                break;
            case 2:
                logEvent(parcel.readString(), parcel.readString(), (Bundle) C3069ab.m18224a(parcel, Bundle.CREATOR), C3069ab.m18226a(parcel), C3069ab.m18226a(parcel), parcel.readLong());
                break;
            case 3:
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                Bundle bundle = (Bundle) C3069ab.m18224a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder == null) {
                    mbVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface instanceof AbstractC3408lz) {
                        mbVar = (AbstractC3408lz) queryLocalInterface;
                    } else {
                        mbVar = new C3411mb(readStrongBinder);
                    }
                }
                logEventAndBundle(readString, readString2, bundle, mbVar, parcel.readLong());
                break;
            case 4:
                setUserProperty(parcel.readString(), parcel.readString(), AbstractC2989d.AbstractBinderC2990a.m18350a(parcel.readStrongBinder()), C3069ab.m18226a(parcel), parcel.readLong());
                break;
            case 5:
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                boolean a = C3069ab.m18226a(parcel);
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface2 instanceof AbstractC3408lz) {
                        lzVar = (AbstractC3408lz) queryLocalInterface2;
                    } else {
                        lzVar = new C3411mb(readStrongBinder2);
                    }
                }
                getUserProperties(readString3, readString4, a, lzVar);
                break;
            case 6:
                String readString5 = parcel.readString();
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface3 instanceof AbstractC3408lz) {
                        lzVar13 = (AbstractC3408lz) queryLocalInterface3;
                    } else {
                        lzVar13 = new C3411mb(readStrongBinder3);
                    }
                }
                getMaxUserProperties(readString5, lzVar13);
                break;
            case 7:
                setUserId(parcel.readString(), parcel.readLong());
                break;
            case 8:
                setConditionalUserProperty((Bundle) C3069ab.m18224a(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case 9:
                clearConditionalUserProperty(parcel.readString(), parcel.readString(), (Bundle) C3069ab.m18224a(parcel, Bundle.CREATOR));
                break;
            case 10:
                String readString6 = parcel.readString();
                String readString7 = parcel.readString();
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface4 instanceof AbstractC3408lz) {
                        lzVar12 = (AbstractC3408lz) queryLocalInterface4;
                    } else {
                        lzVar12 = new C3411mb(readStrongBinder4);
                    }
                }
                getConditionalUserProperties(readString6, readString7, lzVar12);
                break;
            case 11:
                setMeasurementEnabled(C3069ab.m18226a(parcel), parcel.readLong());
                break;
            case 12:
                resetAnalyticsData(parcel.readLong());
                break;
            case 13:
                setMinimumSessionDuration(parcel.readLong());
                break;
            case 14:
                setSessionTimeoutDuration(parcel.readLong());
                break;
            case 15:
                setCurrentScreen(AbstractC2989d.AbstractBinderC2990a.m18350a(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readLong());
                break;
            case 16:
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface5 instanceof AbstractC3408lz) {
                        lzVar11 = (AbstractC3408lz) queryLocalInterface5;
                    } else {
                        lzVar11 = new C3411mb(readStrongBinder5);
                    }
                }
                getCurrentScreenName(lzVar11);
                break;
            case 17:
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface6 instanceof AbstractC3408lz) {
                        lzVar10 = (AbstractC3408lz) queryLocalInterface6;
                    } else {
                        lzVar10 = new C3411mb(readStrongBinder6);
                    }
                }
                getCurrentScreenClass(lzVar10);
                break;
            case 18:
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    if (queryLocalInterface7 instanceof AbstractC3415mf) {
                        mfVar = (AbstractC3415mf) queryLocalInterface7;
                    } else {
                        mfVar = new C3417mh(readStrongBinder7);
                    }
                }
                setInstanceIdProvider(mfVar);
                break;
            case 19:
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface8 instanceof AbstractC3408lz) {
                        lzVar9 = (AbstractC3408lz) queryLocalInterface8;
                    } else {
                        lzVar9 = new C3411mb(readStrongBinder8);
                    }
                }
                getCachedAppInstanceId(lzVar9);
                break;
            case 20:
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface9 instanceof AbstractC3408lz) {
                        lzVar8 = (AbstractC3408lz) queryLocalInterface9;
                    } else {
                        lzVar8 = new C3411mb(readStrongBinder9);
                    }
                }
                getAppInstanceId(lzVar8);
                break;
            case 21:
                IBinder readStrongBinder10 = parcel.readStrongBinder();
                if (readStrongBinder10 != null) {
                    IInterface queryLocalInterface10 = readStrongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface10 instanceof AbstractC3408lz) {
                        lzVar7 = (AbstractC3408lz) queryLocalInterface10;
                    } else {
                        lzVar7 = new C3411mb(readStrongBinder10);
                    }
                }
                getGmpAppId(lzVar7);
                break;
            case 22:
                IBinder readStrongBinder11 = parcel.readStrongBinder();
                if (readStrongBinder11 != null) {
                    IInterface queryLocalInterface11 = readStrongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface11 instanceof AbstractC3408lz) {
                        lzVar6 = (AbstractC3408lz) queryLocalInterface11;
                    } else {
                        lzVar6 = new C3411mb(readStrongBinder11);
                    }
                }
                generateEventId(lzVar6);
                break;
            case 23:
                beginAdUnitExposure(parcel.readString(), parcel.readLong());
                break;
            case 24:
                endAdUnitExposure(parcel.readString(), parcel.readLong());
                break;
            case 25:
                onActivityStarted(AbstractC2989d.AbstractBinderC2990a.m18350a(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 26:
                onActivityStopped(AbstractC2989d.AbstractBinderC2990a.m18350a(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 27:
                onActivityCreated(AbstractC2989d.AbstractBinderC2990a.m18350a(parcel.readStrongBinder()), (Bundle) C3069ab.m18224a(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case 28:
                onActivityDestroyed(AbstractC2989d.AbstractBinderC2990a.m18350a(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 29:
                onActivityPaused(AbstractC2989d.AbstractBinderC2990a.m18350a(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 30:
                onActivityResumed(AbstractC2989d.AbstractBinderC2990a.m18350a(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 31:
                AbstractC2989d a2 = AbstractC2989d.AbstractBinderC2990a.m18350a(parcel.readStrongBinder());
                IBinder readStrongBinder12 = parcel.readStrongBinder();
                if (readStrongBinder12 != null) {
                    IInterface queryLocalInterface12 = readStrongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface12 instanceof AbstractC3408lz) {
                        lzVar5 = (AbstractC3408lz) queryLocalInterface12;
                    } else {
                        lzVar5 = new C3411mb(readStrongBinder12);
                    }
                }
                onActivitySaveInstanceState(a2, lzVar5, parcel.readLong());
                break;
            case 32:
                Bundle bundle2 = (Bundle) C3069ab.m18224a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder13 = parcel.readStrongBinder();
                if (readStrongBinder13 != null) {
                    IInterface queryLocalInterface13 = readStrongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface13 instanceof AbstractC3408lz) {
                        lzVar4 = (AbstractC3408lz) queryLocalInterface13;
                    } else {
                        lzVar4 = new C3411mb(readStrongBinder13);
                    }
                }
                performAction(bundle2, lzVar4, parcel.readLong());
                break;
            case 33:
                logHealthData(parcel.readInt(), parcel.readString(), AbstractC2989d.AbstractBinderC2990a.m18350a(parcel.readStrongBinder()), AbstractC2989d.AbstractBinderC2990a.m18350a(parcel.readStrongBinder()), AbstractC2989d.AbstractBinderC2990a.m18350a(parcel.readStrongBinder()));
                break;
            case 34:
                IBinder readStrongBinder14 = parcel.readStrongBinder();
                if (readStrongBinder14 != null) {
                    IInterface queryLocalInterface14 = readStrongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    if (queryLocalInterface14 instanceof AbstractC3414me) {
                        meVar3 = (AbstractC3414me) queryLocalInterface14;
                    } else {
                        meVar3 = new C3416mg(readStrongBinder14);
                    }
                }
                setEventInterceptor(meVar3);
                break;
            case 35:
                IBinder readStrongBinder15 = parcel.readStrongBinder();
                if (readStrongBinder15 != null) {
                    IInterface queryLocalInterface15 = readStrongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    if (queryLocalInterface15 instanceof AbstractC3414me) {
                        meVar2 = (AbstractC3414me) queryLocalInterface15;
                    } else {
                        meVar2 = new C3416mg(readStrongBinder15);
                    }
                }
                registerOnMeasurementEventListener(meVar2);
                break;
            case 36:
                IBinder readStrongBinder16 = parcel.readStrongBinder();
                if (readStrongBinder16 != null) {
                    IInterface queryLocalInterface16 = readStrongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    if (queryLocalInterface16 instanceof AbstractC3414me) {
                        meVar = (AbstractC3414me) queryLocalInterface16;
                    } else {
                        meVar = new C3416mg(readStrongBinder16);
                    }
                }
                unregisterOnMeasurementEventListener(meVar);
                break;
            case 37:
                initForTests(C3069ab.m18221b(parcel));
                break;
            case 38:
                IBinder readStrongBinder17 = parcel.readStrongBinder();
                if (readStrongBinder17 != null) {
                    IInterface queryLocalInterface17 = readStrongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface17 instanceof AbstractC3408lz) {
                        lzVar3 = (AbstractC3408lz) queryLocalInterface17;
                    } else {
                        lzVar3 = new C3411mb(readStrongBinder17);
                    }
                }
                getTestFlag(lzVar3, parcel.readInt());
                break;
            case 39:
                setDataCollectionEnabled(C3069ab.m18226a(parcel));
                break;
            case 40:
                IBinder readStrongBinder18 = parcel.readStrongBinder();
                if (readStrongBinder18 != null) {
                    IInterface queryLocalInterface18 = readStrongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface18 instanceof AbstractC3408lz) {
                        lzVar2 = (AbstractC3408lz) queryLocalInterface18;
                    } else {
                        lzVar2 = new C3411mb(readStrongBinder18);
                    }
                }
                isDataCollectionEnabled(lzVar2);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
