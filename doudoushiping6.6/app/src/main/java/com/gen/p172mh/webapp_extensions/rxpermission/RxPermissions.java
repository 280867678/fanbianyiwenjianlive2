package com.gen.p172mh.webapp_extensions.rxpermission;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.text.TextUtils;
import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17741af;
import io.reactivex.AbstractC18590z;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.rxpermission.RxPermissions */
/* loaded from: classes4.dex */
public class RxPermissions {
    static final String TAG = "RxPermissions";
    static final Object TRIGGER = new Object();
    RxPermissionsFragment mRxPermissionsFragment;

    public RxPermissions(@AbstractC0208af Activity activity) {
        this.mRxPermissionsFragment = getRxPermissionsFragment(activity);
    }

    private RxPermissionsFragment getRxPermissionsFragment(Activity activity) {
        RxPermissionsFragment findRxPermissionsFragment = findRxPermissionsFragment(activity);
        if (!(findRxPermissionsFragment == null)) {
            return findRxPermissionsFragment;
        }
        RxPermissionsFragment rxPermissionsFragment = new RxPermissionsFragment();
        FragmentManager fragmentManager = activity.getFragmentManager();
        fragmentManager.beginTransaction().add(rxPermissionsFragment, TAG).commitAllowingStateLoss();
        fragmentManager.executePendingTransactions();
        return rxPermissionsFragment;
    }

    private RxPermissionsFragment findRxPermissionsFragment(Activity activity) {
        return (RxPermissionsFragment) activity.getFragmentManager().findFragmentByTag(TAG);
    }

    public void setLogging(boolean z) {
        this.mRxPermissionsFragment.setLogging(z);
    }

    public <T> AbstractC17741af<T, Boolean> ensure(final String... strArr) {
        return new AbstractC17741af<T, Boolean>() { // from class: com.gen.mh.webapp_extensions.rxpermission.RxPermissions.1
            @Override // io.reactivex.AbstractC17741af
            public AbstractC17740ae<Boolean> apply(AbstractC18590z<T> zVar) {
                return RxPermissions.this.request(zVar, strArr).m15333b(strArr.length).m15097o(new AbstractC17774h<List<Permission>, AbstractC17740ae<Boolean>>() { // from class: com.gen.mh.webapp_extensions.rxpermission.RxPermissions.1.1
                    public AbstractC17740ae<Boolean> apply(List<Permission> list) throws Exception {
                        if (list.isEmpty()) {
                            return AbstractC18590z.m15205e();
                        }
                        for (Permission permission : list) {
                            if (!permission.granted) {
                                return AbstractC18590z.m15369a(false);
                            }
                        }
                        return AbstractC18590z.m15369a(true);
                    }
                });
            }
        };
    }

    public <T> AbstractC17741af<T, Permission> ensureEach(final String... strArr) {
        return new AbstractC17741af<T, Permission>() { // from class: com.gen.mh.webapp_extensions.rxpermission.RxPermissions.2
            @Override // io.reactivex.AbstractC17741af
            public AbstractC17740ae<Permission> apply(AbstractC18590z<T> zVar) {
                return RxPermissions.this.request(zVar, strArr);
            }
        };
    }

    public <T> AbstractC17741af<T, Permission> ensureEachCombined(final String... strArr) {
        return new AbstractC17741af<T, Permission>() { // from class: com.gen.mh.webapp_extensions.rxpermission.RxPermissions.3
            @Override // io.reactivex.AbstractC17741af
            public AbstractC17740ae<Permission> apply(AbstractC18590z<T> zVar) {
                return RxPermissions.this.request(zVar, strArr).m15333b(strArr.length).m15097o(new AbstractC17774h<List<Permission>, AbstractC17740ae<Permission>>() { // from class: com.gen.mh.webapp_extensions.rxpermission.RxPermissions.3.1
                    public AbstractC17740ae<Permission> apply(List<Permission> list) throws Exception {
                        if (list.isEmpty()) {
                            return AbstractC18590z.m15205e();
                        }
                        return AbstractC18590z.m15369a(new Permission(list));
                    }
                });
            }
        };
    }

    public AbstractC18590z<Boolean> request(String... strArr) {
        return AbstractC18590z.m15369a(TRIGGER).m15426a(ensure(strArr));
    }

    public AbstractC18590z<Permission> requestEach(String... strArr) {
        return AbstractC18590z.m15369a(TRIGGER).m15426a(ensureEach(strArr));
    }

    public AbstractC18590z<Permission> requestEachCombined(String... strArr) {
        return AbstractC18590z.m15369a(TRIGGER).m15426a(ensureEachCombined(strArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC18590z<Permission> request(AbstractC18590z<?> zVar, final String... strArr) {
        if (strArr != null && strArr.length != 0) {
            return oneOf(zVar, pending(strArr)).m15097o(new AbstractC17774h<Object, AbstractC18590z<Permission>>() { // from class: com.gen.mh.webapp_extensions.rxpermission.RxPermissions.4
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // io.reactivex.p468c.AbstractC17774h
                public AbstractC18590z<Permission> apply(Object obj) throws Exception {
                    return RxPermissions.this.requestImplementation(strArr);
                }
            });
        }
        throw new IllegalArgumentException("RxPermissions.request/requestEach requires at least one input permission");
    }

    private AbstractC18590z<?> pending(String... strArr) {
        for (String str : strArr) {
            if (!this.mRxPermissionsFragment.containsByPermission(str)) {
                return AbstractC18590z.m15205e();
            }
        }
        return AbstractC18590z.m15369a(TRIGGER);
    }

    private AbstractC18590z<?> oneOf(AbstractC18590z<?> zVar, AbstractC18590z<?> zVar2) {
        if (zVar == null) {
            return AbstractC18590z.m15369a(TRIGGER);
        }
        return AbstractC18590z.m15319b(zVar, zVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    public AbstractC18590z<Permission> requestImplementation(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        ArrayList arrayList2 = new ArrayList();
        for (String str : strArr) {
            this.mRxPermissionsFragment.log("Requesting permission " + str);
            if (isGranted(str)) {
                arrayList.add(AbstractC18590z.m15369a(new Permission(str, true, false)));
            } else if (isRevoked(str)) {
                arrayList.add(AbstractC18590z.m15369a(new Permission(str, false, false)));
            } else {
                PublishSubject<Permission> subjectByPermission = this.mRxPermissionsFragment.getSubjectByPermission(str);
                if (subjectByPermission == null) {
                    arrayList2.add(str);
                    subjectByPermission = PublishSubject.m15629a();
                    this.mRxPermissionsFragment.setSubjectForPermission(str, subjectByPermission);
                }
                arrayList.add(subjectByPermission);
            }
        }
        if (!arrayList2.isEmpty()) {
            requestPermissionsFromFragment((String[]) arrayList2.toArray(new String[arrayList2.size()]));
        }
        return AbstractC18590z.m15459a((AbstractC17740ae) AbstractC18590z.m15187e((Iterable) arrayList));
    }

    public AbstractC18590z<Boolean> shouldShowRequestPermissionRationale(Activity activity, String... strArr) {
        if (!isMarshmallow()) {
            return AbstractC18590z.m15369a(false);
        }
        return AbstractC18590z.m15369a(Boolean.valueOf(shouldShowRequestPermissionRationaleImplementation(activity, strArr)));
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

    @TargetApi(23)
    void requestPermissionsFromFragment(String[] strArr) {
        RxPermissionsFragment rxPermissionsFragment = this.mRxPermissionsFragment;
        rxPermissionsFragment.log("requestPermissionsFromFragment " + TextUtils.join(", ", strArr));
        this.mRxPermissionsFragment.requestPermissions(strArr);
    }

    public boolean isGranted(String str) {
        return !isMarshmallow() || this.mRxPermissionsFragment.isGranted(str);
    }

    public boolean isRevoked(String str) {
        return isMarshmallow() && this.mRxPermissionsFragment.isRevoked(str);
    }

    boolean isMarshmallow() {
        return Build.VERSION.SDK_INT >= 23;
    }

    void onRequestPermissionsResult(String[] strArr, int[] iArr) {
        this.mRxPermissionsFragment.onRequestPermissionsResult(strArr, iArr, new boolean[strArr.length]);
    }
}
