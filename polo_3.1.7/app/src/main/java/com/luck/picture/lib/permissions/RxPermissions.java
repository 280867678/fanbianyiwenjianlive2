package com.luck.picture.lib.permissions;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import f.a.a0.h;
import f.a.m;
import f.a.p;
import f.a.q;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class RxPermissions {
    public static final String TAG = "RxPermissions";
    public static final Object TRIGGER = new Object();
    public RxPermissionsFragment mRxPermissionsFragment;

    public RxPermissions(@NonNull Activity activity) {
        this.mRxPermissionsFragment = getRxPermissionsFragment(activity);
    }

    private RxPermissionsFragment findRxPermissionsFragment(Activity activity) {
        return (RxPermissionsFragment) activity.getFragmentManager().findFragmentByTag(TAG);
    }

    private RxPermissionsFragment getRxPermissionsFragment(Activity activity) {
        Exception e2;
        RxPermissionsFragment rxPermissionsFragment;
        RxPermissionsFragment rxPermissionsFragment2;
        try {
            rxPermissionsFragment = findRxPermissionsFragment(activity);
            if (!(rxPermissionsFragment == null)) {
                return rxPermissionsFragment;
            }
            try {
                rxPermissionsFragment2 = new RxPermissionsFragment();
            } catch (Exception e3) {
                e2 = e3;
            }
            try {
                FragmentManager fragmentManager = activity.getFragmentManager();
                fragmentManager.beginTransaction().add(rxPermissionsFragment2, TAG).commitAllowingStateLoss();
                fragmentManager.executePendingTransactions();
                return rxPermissionsFragment2;
            } catch (Exception e4) {
                e2 = e4;
                rxPermissionsFragment = rxPermissionsFragment2;
                e2.printStackTrace();
                return rxPermissionsFragment;
            }
        } catch (Exception e5) {
            e2 = e5;
            rxPermissionsFragment = null;
        }
    }

    private m<?> oneOf(m<?> mVar, m<?> mVar2) {
        if (mVar == null) {
            return m.a(TRIGGER);
        }
        return m.a(mVar, mVar2);
    }

    private m<?> pending(String... strArr) {
        for (String str : strArr) {
            if (!this.mRxPermissionsFragment.containsByPermission(str)) {
                return m.k();
            }
        }
        return m.a(TRIGGER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    public m<Permission> requestImplementation(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        ArrayList arrayList2 = new ArrayList();
        for (String str : strArr) {
            this.mRxPermissionsFragment.log("Requesting permission " + str);
            if (isGranted(str)) {
                arrayList.add(m.a(new Permission(str, true, false)));
            } else if (isRevoked(str)) {
                arrayList.add(m.a(new Permission(str, false, false)));
            } else {
                PublishSubject<Permission> subjectByPermission = this.mRxPermissionsFragment.getSubjectByPermission(str);
                if (subjectByPermission == null) {
                    arrayList2.add(str);
                    subjectByPermission = PublishSubject.m();
                    this.mRxPermissionsFragment.setSubjectForPermission(str, subjectByPermission);
                }
                arrayList.add(subjectByPermission);
            }
        }
        if (!arrayList2.isEmpty()) {
            requestPermissionsFromFragment((String[]) arrayList2.toArray(new String[arrayList2.size()]));
        }
        return m.b(m.a((Iterable) arrayList));
    }

    @TargetApi(23)
    private boolean shouldShowRequestPermissionRationaleImplementation(Activity activity, String... strArr) {
        for (String str : strArr) {
            if (!(isGranted(str) || activity.shouldShowRequestPermissionRationale(str))) {
                return false;
            }
        }
        return true;
    }

    public <T> q<T, Boolean> ensure(final String... strArr) {
        return new q<T, Boolean>() { // from class: com.luck.picture.lib.permissions.RxPermissions.1
            @Override // f.a.q
            public p<Boolean> apply(m<T> mVar) {
                return RxPermissions.this.request(mVar, strArr).a(strArr.length).a((h) new h<List<Permission>, p<Boolean>>() { // from class: com.luck.picture.lib.permissions.RxPermissions.1.1
                    public p<Boolean> apply(List<Permission> list) throws Exception {
                        if (list.isEmpty()) {
                            return m.k();
                        }
                        for (Permission permission : list) {
                            if (!permission.granted) {
                                return m.a(false);
                            }
                        }
                        return m.a(true);
                    }
                });
            }
        };
    }

    public <T> q<T, Permission> ensureEach(final String... strArr) {
        return new q<T, Permission>() { // from class: com.luck.picture.lib.permissions.RxPermissions.2
            @Override // f.a.q
            public p<Permission> apply(m<T> mVar) {
                return RxPermissions.this.request(mVar, strArr);
            }
        };
    }

    public boolean isGranted(String str) {
        return !isMarshmallow() || this.mRxPermissionsFragment.isGranted(str);
    }

    public boolean isMarshmallow() {
        return Build.VERSION.SDK_INT >= 23;
    }

    public boolean isRevoked(String str) {
        return isMarshmallow() && this.mRxPermissionsFragment.isRevoked(str);
    }

    public void onRequestPermissionsResult(String[] strArr, int[] iArr) {
        this.mRxPermissionsFragment.onRequestPermissionsResult(strArr, iArr, new boolean[strArr.length]);
    }

    public m<Boolean> request(String... strArr) {
        return m.a(TRIGGER).a(ensure(strArr));
    }

    public m<Permission> requestEach(String... strArr) {
        return m.a(TRIGGER).a(ensureEach(strArr));
    }

    @TargetApi(23)
    public void requestPermissionsFromFragment(String[] strArr) {
        RxPermissionsFragment rxPermissionsFragment = this.mRxPermissionsFragment;
        rxPermissionsFragment.log("requestPermissionsFromFragment " + TextUtils.join(", ", strArr));
        this.mRxPermissionsFragment.requestPermissions(strArr);
    }

    public void setLogging(boolean z) {
        this.mRxPermissionsFragment.setLogging(z);
    }

    public m<Boolean> shouldShowRequestPermissionRationale(Activity activity, String... strArr) {
        if (!isMarshmallow()) {
            return m.a(false);
        }
        return m.a(Boolean.valueOf(shouldShowRequestPermissionRationaleImplementation(activity, strArr)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public m<Permission> request(m<?> mVar, final String... strArr) {
        if (strArr != null && strArr.length != 0) {
            return oneOf(mVar, pending(strArr)).a(new h<Object, m<Permission>>() { // from class: com.luck.picture.lib.permissions.RxPermissions.3
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // f.a.a0.h
                public m<Permission> apply(Object obj) throws Exception {
                    return RxPermissions.this.requestImplementation(strArr);
                }
            });
        }
        throw new IllegalArgumentException("RxPermissions.request/requestEach requires at least one input permission");
    }
}
