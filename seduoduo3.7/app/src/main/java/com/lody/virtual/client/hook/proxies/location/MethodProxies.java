package com.lody.virtual.client.hook.proxies.location;

import android.location.LocationRequest;
import android.os.Build;
import com.lody.virtual.client.hook.base.MethodProxy;
import com.lody.virtual.client.hook.base.ReplaceLastPkgMethodProxy;
import com.lody.virtual.client.ipc.VirtualLocationManager;
import com.lody.virtual.helper.utils.ArrayUtils;
import com.lody.virtual.helper.utils.Reflect;
import com.lody.virtual.remote.vloc.VLocation;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import mirror.RefBoolean;
import mirror.RefObject;
import mirror.android.location.LocationManager;
import mirror.android.location.LocationRequestL;

/* loaded from: classes2.dex */
public class MethodProxies {

    /* loaded from: classes2.dex */
    static class AddGpsStatusListener extends ReplaceLastPkgMethodProxy {
        public AddGpsStatusListener() {
            super("addGpsStatusListener");
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (!MethodProxy.isFakeLocationEnable()) {
                return super.call(obj, method, objArr);
            }
            Object first = ArrayUtils.getFirst(objArr, LocationManager.GpsStatusListenerTransport.TYPE);
            Object obj2 = LocationManager.GpsStatusListenerTransport.this$0.get(first);
            LocationManager.GpsStatusListenerTransport.onGpsStarted.call(first, new Object[0]);
            LocationManager.GpsStatusListenerTransport.onFirstFix.call(first, 0);
            if (LocationManager.GpsStatusListenerTransport.mListener.get(first) != null) {
                MockLocationHelper.invokeSvStatusChanged(first);
            } else {
                MockLocationHelper.invokeNmeaReceived(first);
            }
            GPSListenerThread.get().addListenerTransport(obj2);
            return true;
        }

        public AddGpsStatusListener(String str) {
            super(str);
        }
    }

    /* loaded from: classes2.dex */
    static class GetBestProvider extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return MethodProxy.isFakeLocationEnable() ? "gps" : super.call(obj, method, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getBestProvider";
        }
    }

    /* loaded from: classes2.dex */
    static class GetLastKnownLocation extends GetLastLocation {
        @Override // com.lody.virtual.client.hook.base.StaticMethodProxy, com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getLastKnownLocation";
        }
    }

    /* loaded from: classes2.dex */
    static class GetLastLocation extends ReplaceLastPkgMethodProxy {
        public GetLastLocation() {
            super("getLastLocation");
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (!(objArr[0] instanceof String)) {
                MethodProxies.fixLocationRequest((LocationRequest) objArr[0]);
            }
            if (!MethodProxy.isFakeLocationEnable()) {
                return super.call(obj, method, objArr);
            }
            VLocation location = VirtualLocationManager.get().getLocation();
            if (location != null) {
                return location.toSysLocation();
            }
            return null;
        }
    }

    /* loaded from: classes2.dex */
    static class IsProviderEnabled extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (!MethodProxy.isFakeLocationEnable()) {
                return super.call(obj, method, objArr);
            }
            String str = (String) objArr[0];
            if (!"passive".equals(str) && !"gps".equals(str) && !"network".equals(str)) {
                return false;
            }
            return true;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "isProviderEnabled";
        }
    }

    /* loaded from: classes2.dex */
    static class RegisterGnssStatusCallback extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (!MethodProxy.isFakeLocationEnable()) {
                return super.call(obj, method, objArr);
            }
            Object first = ArrayUtils.getFirst(objArr, LocationManager.GnssStatusListenerTransport.TYPE);
            if (first != null) {
                LocationManager.GnssStatusListenerTransport.onGnssStarted.call(first, new Object[0]);
                if (LocationManager.GnssStatusListenerTransport.mGpsListener.get(first) != null) {
                    MockLocationHelper.invokeSvStatusChanged(first);
                } else {
                    MockLocationHelper.invokeNmeaReceived(first);
                }
                LocationManager.GnssStatusListenerTransport.onFirstFix.call(first, 0);
                GPSListenerThread.get().addListenerTransport(LocationManager.GnssStatusListenerTransport.this$0.get(first));
            }
            return true;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "registerGnssStatusCallback";
        }
    }

    /* loaded from: classes2.dex */
    static class RemoveGpsStatusListener extends ReplaceLastPkgMethodProxy {
        public RemoveGpsStatusListener() {
            super("removeGpsStatusListener");
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (MethodProxy.isFakeLocationEnable()) {
                return 0;
            }
            return super.call(obj, method, objArr);
        }

        public RemoveGpsStatusListener(String str) {
            super(str);
        }
    }

    /* loaded from: classes2.dex */
    static class RemoveUpdates extends ReplaceLastPkgMethodProxy {
        public RemoveUpdates() {
            super("removeUpdates");
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (MethodProxy.isFakeLocationEnable()) {
                return 0;
            }
            return super.call(obj, method, objArr);
        }
    }

    /* loaded from: classes2.dex */
    static class RequestLocationUpdates extends ReplaceLastPkgMethodProxy {
        public RequestLocationUpdates() {
            super("requestLocationUpdates");
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (Build.VERSION.SDK_INT > 16) {
                MethodProxies.fixLocationRequest((LocationRequest) objArr[0]);
            }
            if (!MethodProxy.isFakeLocationEnable()) {
                return super.call(obj, method, objArr);
            }
            Object first = ArrayUtils.getFirst(objArr, LocationManager.ListenerTransport.TYPE);
            if (first != null) {
                Object obj2 = LocationManager.ListenerTransport.this$0.get(first);
                MockLocationHelper.setGpsStatus(obj2);
                GPSListenerThread.get().addListenerTransport(obj2);
            }
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    static class UnregisterGnssStatusCallback extends RemoveGpsStatusListener {
        public UnregisterGnssStatusCallback() {
            super("unregisterGnssStatusCallback");
        }
    }

    /* loaded from: classes2.dex */
    static class getAllProviders extends getProviders {
        @Override // com.lody.virtual.client.hook.proxies.location.MethodProxies.getProviders, com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getAllProviders";
        }
    }

    /* loaded from: classes2.dex */
    static class getProviderProperties extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object afterCall(Object obj, Method method, Object[] objArr, Object obj2) throws Throwable {
            if (!MethodProxy.isFakeLocationEnable()) {
                super.afterCall(obj, method, objArr, obj2);
                return obj2;
            }
            try {
                Reflect.m8619on(obj2).set("mRequiresNetwork", false);
                Reflect.m8619on(obj2).set("mRequiresCell", false);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return obj2;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getProviderProperties";
        }
    }

    /* loaded from: classes2.dex */
    static class getProviders extends MethodProxy {
        public static List PROVIDERS = Arrays.asList("gps", "passive", "network");

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return PROVIDERS;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getProviders";
        }
    }

    /* loaded from: classes2.dex */
    static class locationCallbackFinished extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (MethodProxy.isFakeLocationEnable()) {
                return true;
            }
            return super.call(obj, method, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "locationCallbackFinished";
        }
    }

    /* loaded from: classes2.dex */
    static class sendExtraCommand extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            if (MethodProxy.isFakeLocationEnable()) {
                return true;
            }
            return super.call(obj, method, objArr);
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "sendExtraCommand";
        }
    }

    public static void fixLocationRequest(LocationRequest locationRequest) {
        if (locationRequest != null) {
            RefBoolean refBoolean = LocationRequestL.mHideFromAppOps;
            if (refBoolean != null) {
                refBoolean.set(locationRequest, false);
            }
            RefObject<Object> refObject = LocationRequestL.mWorkSource;
            if (refObject != null) {
                refObject.set(locationRequest, null);
            }
        }
    }
}
