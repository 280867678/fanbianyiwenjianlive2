package com.amap.api.maps;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.support.p025v4.app.Fragment;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.amap.api.p213a.p214a.C2044en;
import com.amap.api.p213a.p214a.InstanceFactory;
import com.amap.api.p213a.p214a.MapFragmentDelegateImp;
import com.autonavi.amap.mapcore.interfaces.IAMap;
import com.autonavi.amap.mapcore.interfaces.IMapFragmentDelegate;

/* loaded from: classes.dex */
public class SupportMapFragment extends Fragment {

    /* renamed from: a */
    private AMap f11932a;

    /* renamed from: b */
    private IMapFragmentDelegate f11933b;

    public static SupportMapFragment newInstance() {
        return newInstance(new AMapOptions());
    }

    public static SupportMapFragment newInstance(AMapOptions aMapOptions) {
        SupportMapFragment supportMapFragment = new SupportMapFragment();
        Bundle bundle = new Bundle();
        try {
            Parcel obtain = Parcel.obtain();
            aMapOptions.writeToParcel(obtain, 0);
            bundle.putByteArray("MAP_OPTIONS", obtain.marshall());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        supportMapFragment.setArguments(bundle);
        return supportMapFragment;
    }

    protected IMapFragmentDelegate getMapFragmentDelegate(Context context) {
        if (this.f11933b == null) {
            try {
                this.f11933b = (IMapFragmentDelegate) InstanceFactory.m14702a(context, C2044en.m15376e(), "com.amap.api.wrapper.MapFragmentDelegateWrapper", MapFragmentDelegateImp.class, new Class[]{Integer.TYPE}, new Object[]{0});
            } catch (Throwable unused) {
            }
            if (this.f11933b == null) {
                this.f11933b = new MapFragmentDelegateImp(0);
                this.f11933b.setContext(context);
            }
        }
        return this.f11933b;
    }

    /* renamed from: a */
    private IMapFragmentDelegate m12764a() {
        return getMapFragmentDelegate(getActivity());
    }

    public AMap getMap() {
        IMapFragmentDelegate a = m12764a();
        if (a == null) {
            return null;
        }
        try {
            IAMap map = a.getMap();
            if (map == null) {
                return null;
            }
            if (this.f11932a == null) {
                this.f11932a = new AMap(map);
            }
            return this.f11932a;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // android.support.p025v4.app.Fragment
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        super.onInflate(activity, attributeSet, bundle);
        try {
            getMapFragmentDelegate(activity).onInflate(activity, new AMapOptions(), bundle);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (bundle == null) {
            try {
                bundle = getArguments();
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
        return m12764a().onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // android.support.p025v4.app.Fragment
    public void onResume() {
        super.onResume();
        try {
            m12764a().onResume();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void onPause() {
        super.onPause();
        try {
            m12764a().onPause();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroyView() {
        try {
            m12764a().onDestroyView();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onDestroyView();
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroy() {
        try {
            m12764a().onDestroy();
            this.f11932a = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onDestroy();
    }

    @Override // android.support.p025v4.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        try {
            m12764a().onLowMemory();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        try {
            m12764a().onSaveInstanceState(bundle);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.support.p025v4.app.Fragment
    public void setArguments(Bundle bundle) {
        super.setArguments(bundle);
    }

    @Override // android.support.p025v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            m12764a().setVisibility(0);
        } else {
            m12764a().setVisibility(8);
        }
    }
}
