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
public class TextureSupportMapFragment extends Fragment {

    /* renamed from: a */
    private AMap f11962a;

    /* renamed from: b */
    private IMapFragmentDelegate f11963b;

    public static TextureSupportMapFragment newInstance() {
        return newInstance(new AMapOptions());
    }

    public static TextureSupportMapFragment newInstance(AMapOptions aMapOptions) {
        TextureSupportMapFragment textureSupportMapFragment = new TextureSupportMapFragment();
        Bundle bundle = new Bundle();
        try {
            Parcel obtain = Parcel.obtain();
            aMapOptions.writeToParcel(obtain, 0);
            bundle.putByteArray("MAP_OPTIONS", obtain.marshall());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        textureSupportMapFragment.setArguments(bundle);
        return textureSupportMapFragment;
    }

    protected IMapFragmentDelegate getMapFragmentDelegate(Context context) {
        if (this.f11963b == null) {
            try {
                this.f11963b = (IMapFragmentDelegate) InstanceFactory.m14702a(context, C2044en.m15376e(), "com.amap.api.wrapper.MapFragmentDelegateWrapper", MapFragmentDelegateImp.class, new Class[]{Integer.TYPE}, new Object[]{1});
            } catch (Throwable unused) {
            }
            if (this.f11963b == null) {
                this.f11963b = new MapFragmentDelegateImp(1);
                this.f11963b.setContext(context);
            }
        }
        return this.f11963b;
    }

    /* renamed from: a */
    private IMapFragmentDelegate m12760a() {
        return getMapFragmentDelegate(getActivity());
    }

    public AMap getMap() {
        IMapFragmentDelegate a = m12760a();
        if (a == null) {
            return null;
        }
        try {
            IAMap map = a.getMap();
            if (map == null) {
                return null;
            }
            if (this.f11962a == null) {
                this.f11962a = new AMap(map);
            }
            return this.f11962a;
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
        return m12760a().onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // android.support.p025v4.app.Fragment
    public void onResume() {
        super.onResume();
        try {
            m12760a().onResume();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void onPause() {
        super.onPause();
        try {
            m12760a().onPause();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroyView() {
        try {
            m12760a().onDestroyView();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onDestroyView();
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroy() {
        try {
            m12760a().onDestroy();
            this.f11962a = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onDestroy();
    }

    @Override // android.support.p025v4.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        try {
            m12760a().onLowMemory();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        try {
            m12760a().onSaveInstanceState(bundle);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.support.p025v4.app.Fragment
    public void setArguments(Bundle bundle) {
        try {
            super.setArguments(bundle);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            m12760a().setVisibility(0);
        } else {
            m12760a().setVisibility(8);
        }
    }
}
