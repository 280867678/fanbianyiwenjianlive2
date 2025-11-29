package com.permissionx.guolindev.request;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.fragment.app.Fragment;
import com.google.android.exoplayer2.util.AbstractC1471hp;
import com.google.android.exoplayer2.util.AbstractC1506ip;
import com.google.android.exoplayer2.util.AbstractC2119zp;
import com.google.android.exoplayer2.util.C1295cq;
import com.google.android.exoplayer2.util.C1510it;
import com.google.android.exoplayer2.util.C1907tw;
import com.permissionx.guolindev.request.InvisibleFragment;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public final class InvisibleFragment extends Fragment {
    public final ActivityResultLauncher<Intent> OooO;
    public C1295cq OooO0Oo;
    public final ActivityResultLauncher<String[]> OooO0o;
    public AbstractC2119zp OooO0o0;
    public final ActivityResultLauncher<String> OooO0oO;
    public final ActivityResultLauncher<Intent> OooO0oo;
    public final ActivityResultLauncher<Intent> OooOO0;
    public final ActivityResultLauncher<Intent> OooOO0O;
    public final ActivityResultLauncher<Intent> OooOO0o;

    public InvisibleFragment() {
        ActivityResultLauncher<String[]> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: com.google.android.exoplayer2.util.xp
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                InvisibleFragment.OooOOoo(InvisibleFragment.this, (Map) obj);
            }
        });
        C1907tw.OooO0Oo(registerForActivityResult, "registerForActivityResul…esult(grantResults)\n    }");
        this.OooO0o = registerForActivityResult;
        ActivityResultLauncher<String> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.google.android.exoplayer2.util.wp
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                InvisibleFragment.OooOOO(InvisibleFragment.this, (Boolean) obj);
            }
        });
        C1907tw.OooO0Oo(registerForActivityResult2, "registerForActivityResul…sionResult(granted)\n    }");
        this.OooO0oO = registerForActivityResult2;
        ActivityResultLauncher<Intent> registerForActivityResult3 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.google.android.exoplayer2.util.sp
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                InvisibleFragment.OooOo0(InvisibleFragment.this, (ActivityResult) obj);
            }
        });
        C1907tw.OooO0Oo(registerForActivityResult3, "registerForActivityResul…wPermissionResult()\n    }");
        this.OooO0oo = registerForActivityResult3;
        ActivityResultLauncher<Intent> registerForActivityResult4 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.google.android.exoplayer2.util.vp
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                InvisibleFragment.OooOo0o(InvisibleFragment.this, (ActivityResult) obj);
            }
        });
        C1907tw.OooO0Oo(registerForActivityResult4, "registerForActivityResul…sPermissionResult()\n    }");
        this.OooO = registerForActivityResult4;
        ActivityResultLauncher<Intent> registerForActivityResult5 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.google.android.exoplayer2.util.up
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                InvisibleFragment.OooOOo0(InvisibleFragment.this, (ActivityResult) obj);
            }
        });
        C1907tw.OooO0Oo(registerForActivityResult5, "registerForActivityResul…ePermissionResult()\n    }");
        this.OooOO0 = registerForActivityResult5;
        ActivityResultLauncher<Intent> registerForActivityResult6 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.google.android.exoplayer2.util.qp
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                InvisibleFragment.OooOOOO(InvisibleFragment.this, (ActivityResult) obj);
            }
        });
        C1907tw.OooO0Oo(registerForActivityResult6, "registerForActivityResul…sPermissionResult()\n    }");
        this.OooOO0O = registerForActivityResult6;
        ActivityResultLauncher<Intent> registerForActivityResult7 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.google.android.exoplayer2.util.op
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                InvisibleFragment.OooO0o(InvisibleFragment.this, (ActivityResult) obj);
            }
        });
        C1907tw.OooO0Oo(registerForActivityResult7, "registerForActivityResul…issions))\n        }\n    }");
        this.OooOO0o = registerForActivityResult7;
    }

    public static final void OooO0o(InvisibleFragment invisibleFragment, ActivityResult activityResult) {
        C1907tw.OooO0o0(invisibleFragment, "this$0");
        if (invisibleFragment.OooO0Oo()) {
            AbstractC2119zp zpVar = invisibleFragment.OooO0o0;
            if (zpVar != null) {
                C1295cq cqVar = invisibleFragment.OooO0Oo;
                if (cqVar != null) {
                    zpVar.OooO0O0(new ArrayList(cqVar.OooOOOo));
                } else {
                    C1907tw.OooOo00("pb");
                    throw null;
                }
            } else {
                C1907tw.OooOo00("task");
                throw null;
            }
        }
    }

    public static final void OooOOO(InvisibleFragment invisibleFragment, Boolean bool) {
        C1907tw.OooO0o0(invisibleFragment, "this$0");
        C1907tw.OooO0Oo(bool, "granted");
        invisibleFragment.OooO0oO(bool.booleanValue());
    }

    public static final void OooOOOO(InvisibleFragment invisibleFragment, ActivityResult activityResult) {
        C1907tw.OooO0o0(invisibleFragment, "this$0");
        invisibleFragment.OooO0oo();
    }

    public static final void OooOOo0(InvisibleFragment invisibleFragment, ActivityResult activityResult) {
        C1907tw.OooO0o0(invisibleFragment, "this$0");
        invisibleFragment.OooO();
    }

    public static final void OooOOoo(InvisibleFragment invisibleFragment, Map map) {
        C1907tw.OooO0o0(invisibleFragment, "this$0");
        C1907tw.OooO0Oo(map, "grantResults");
        invisibleFragment.OooOO0(map);
    }

    public static final void OooOo0(InvisibleFragment invisibleFragment, ActivityResult activityResult) {
        C1907tw.OooO0o0(invisibleFragment, "this$0");
        invisibleFragment.OooOO0O();
    }

    public static final void OooOo0o(InvisibleFragment invisibleFragment, ActivityResult activityResult) {
        C1907tw.OooO0o0(invisibleFragment, "this$0");
        invisibleFragment.OooOO0o();
    }

    public final void OooO() {
        if (!OooO0Oo()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 30) {
            AbstractC2119zp zpVar = this.OooO0o0;
            if (zpVar != null) {
                zpVar.OooO0OO();
            } else {
                C1907tw.OooOo00("task");
                throw null;
            }
        } else if (Environment.isExternalStorageManager()) {
            AbstractC2119zp zpVar2 = this.OooO0o0;
            if (zpVar2 != null) {
                zpVar2.OooO0OO();
            } else {
                C1907tw.OooOo00("task");
                throw null;
            }
        } else {
            C1295cq cqVar = this.OooO0Oo;
            if (cqVar != null) {
                if (cqVar.OooOOo == null) {
                    if (cqVar == null) {
                        C1907tw.OooOo00("pb");
                        throw null;
                    } else if (cqVar.OooOOoo == null) {
                        return;
                    }
                }
                C1295cq cqVar2 = this.OooO0Oo;
                if (cqVar2 != null) {
                    AbstractC1506ip ipVar = cqVar2.OooOOoo;
                    if (ipVar != null) {
                        if (cqVar2 != null) {
                            C1907tw.OooO0OO(ipVar);
                            AbstractC2119zp zpVar3 = this.OooO0o0;
                            if (zpVar3 != null) {
                                ipVar.OooO00o(zpVar3.OooO0Oo(), C1510it.OooO0O0("android.permission.MANAGE_EXTERNAL_STORAGE"), false);
                            } else {
                                C1907tw.OooOo00("task");
                                throw null;
                            }
                        } else {
                            C1907tw.OooOo00("pb");
                            throw null;
                        }
                    } else if (cqVar2 != null) {
                        AbstractC1471hp hpVar = cqVar2.OooOOo;
                        C1907tw.OooO0OO(hpVar);
                        AbstractC2119zp zpVar4 = this.OooO0o0;
                        if (zpVar4 != null) {
                            hpVar.OooO00o(zpVar4.OooO0Oo(), C1510it.OooO0O0("android.permission.MANAGE_EXTERNAL_STORAGE"));
                        } else {
                            C1907tw.OooOo00("task");
                            throw null;
                        }
                    } else {
                        C1907tw.OooOo00("pb");
                        throw null;
                    }
                } else {
                    C1907tw.OooOo00("pb");
                    throw null;
                }
            } else {
                C1907tw.OooOo00("pb");
                throw null;
            }
        }
    }

    public final boolean OooO0Oo() {
        return (this.OooO0Oo == null || this.OooO0o0 == null) ? false : true;
    }

    public final void OooO0o0() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", requireActivity().getPackageName(), null));
        this.OooOO0o.launch(intent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0055, code lost:
        if (r5.OooOOoo != null) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void OooO0oO(boolean r9) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.permissionx.guolindev.request.InvisibleFragment.OooO0oO(boolean):void");
    }

    public final void OooO0oo() {
        if (!OooO0Oo()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 26) {
            AbstractC2119zp zpVar = this.OooO0o0;
            if (zpVar != null) {
                zpVar.OooO0OO();
            } else {
                C1907tw.OooOo00("task");
                throw null;
            }
        } else if (requireActivity().getPackageManager().canRequestPackageInstalls()) {
            AbstractC2119zp zpVar2 = this.OooO0o0;
            if (zpVar2 != null) {
                zpVar2.OooO0OO();
            } else {
                C1907tw.OooOo00("task");
                throw null;
            }
        } else {
            C1295cq cqVar = this.OooO0Oo;
            if (cqVar != null) {
                if (cqVar.OooOOo == null) {
                    if (cqVar == null) {
                        C1907tw.OooOo00("pb");
                        throw null;
                    } else if (cqVar.OooOOoo == null) {
                        return;
                    }
                }
                C1295cq cqVar2 = this.OooO0Oo;
                if (cqVar2 != null) {
                    AbstractC1506ip ipVar = cqVar2.OooOOoo;
                    if (ipVar != null) {
                        if (cqVar2 != null) {
                            C1907tw.OooO0OO(ipVar);
                            AbstractC2119zp zpVar3 = this.OooO0o0;
                            if (zpVar3 != null) {
                                ipVar.OooO00o(zpVar3.OooO0Oo(), C1510it.OooO0O0("android.permission.REQUEST_INSTALL_PACKAGES"), false);
                            } else {
                                C1907tw.OooOo00("task");
                                throw null;
                            }
                        } else {
                            C1907tw.OooOo00("pb");
                            throw null;
                        }
                    } else if (cqVar2 != null) {
                        AbstractC1471hp hpVar = cqVar2.OooOOo;
                        C1907tw.OooO0OO(hpVar);
                        AbstractC2119zp zpVar4 = this.OooO0o0;
                        if (zpVar4 != null) {
                            hpVar.OooO00o(zpVar4.OooO0Oo(), C1510it.OooO0O0("android.permission.REQUEST_INSTALL_PACKAGES"));
                        } else {
                            C1907tw.OooOo00("task");
                            throw null;
                        }
                    } else {
                        C1907tw.OooOo00("pb");
                        throw null;
                    }
                } else {
                    C1907tw.OooOo00("pb");
                    throw null;
                }
            } else {
                C1907tw.OooOo00("pb");
                throw null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x01b7, code lost:
        if ((!r9.OooOOOO.isEmpty()) != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01ff, code lost:
        if (r9.OooOO0 == false) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0123, code lost:
        if (r9.OooOOoo != null) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0218  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void OooOO0(java.util.Map<java.lang.String, java.lang.Boolean> r9) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.permissionx.guolindev.request.InvisibleFragment.OooOO0(java.util.Map):void");
    }

    public final void OooOO0O() {
        if (!OooO0Oo()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 23) {
            AbstractC2119zp zpVar = this.OooO0o0;
            if (zpVar != null) {
                zpVar.OooO0OO();
            } else {
                C1907tw.OooOo00("task");
                throw null;
            }
        } else if (Settings.canDrawOverlays(getContext())) {
            AbstractC2119zp zpVar2 = this.OooO0o0;
            if (zpVar2 != null) {
                zpVar2.OooO0OO();
            } else {
                C1907tw.OooOo00("task");
                throw null;
            }
        } else {
            C1295cq cqVar = this.OooO0Oo;
            if (cqVar != null) {
                if (cqVar.OooOOo == null) {
                    if (cqVar == null) {
                        C1907tw.OooOo00("pb");
                        throw null;
                    } else if (cqVar.OooOOoo == null) {
                        return;
                    }
                }
                C1295cq cqVar2 = this.OooO0Oo;
                if (cqVar2 != null) {
                    AbstractC1506ip ipVar = cqVar2.OooOOoo;
                    if (ipVar != null) {
                        if (cqVar2 != null) {
                            C1907tw.OooO0OO(ipVar);
                            AbstractC2119zp zpVar3 = this.OooO0o0;
                            if (zpVar3 != null) {
                                ipVar.OooO00o(zpVar3.OooO0Oo(), C1510it.OooO0O0("android.permission.SYSTEM_ALERT_WINDOW"), false);
                            } else {
                                C1907tw.OooOo00("task");
                                throw null;
                            }
                        } else {
                            C1907tw.OooOo00("pb");
                            throw null;
                        }
                    } else if (cqVar2 != null) {
                        AbstractC1471hp hpVar = cqVar2.OooOOo;
                        C1907tw.OooO0OO(hpVar);
                        AbstractC2119zp zpVar4 = this.OooO0o0;
                        if (zpVar4 != null) {
                            hpVar.OooO00o(zpVar4.OooO0Oo(), C1510it.OooO0O0("android.permission.SYSTEM_ALERT_WINDOW"));
                        } else {
                            C1907tw.OooOo00("task");
                            throw null;
                        }
                    } else {
                        C1907tw.OooOo00("pb");
                        throw null;
                    }
                } else {
                    C1907tw.OooOo00("pb");
                    throw null;
                }
            } else {
                C1907tw.OooOo00("pb");
                throw null;
            }
        }
    }

    public final void OooOO0o() {
        if (!OooO0Oo()) {
            return;
        }
        if (Build.VERSION.SDK_INT < 23) {
            AbstractC2119zp zpVar = this.OooO0o0;
            if (zpVar != null) {
                zpVar.OooO0OO();
            } else {
                C1907tw.OooOo00("task");
                throw null;
            }
        } else if (Settings.System.canWrite(getContext())) {
            AbstractC2119zp zpVar2 = this.OooO0o0;
            if (zpVar2 != null) {
                zpVar2.OooO0OO();
            } else {
                C1907tw.OooOo00("task");
                throw null;
            }
        } else {
            C1295cq cqVar = this.OooO0Oo;
            if (cqVar != null) {
                if (cqVar.OooOOo == null) {
                    if (cqVar == null) {
                        C1907tw.OooOo00("pb");
                        throw null;
                    } else if (cqVar.OooOOoo == null) {
                        return;
                    }
                }
                C1295cq cqVar2 = this.OooO0Oo;
                if (cqVar2 != null) {
                    AbstractC1506ip ipVar = cqVar2.OooOOoo;
                    if (ipVar != null) {
                        if (cqVar2 != null) {
                            C1907tw.OooO0OO(ipVar);
                            AbstractC2119zp zpVar3 = this.OooO0o0;
                            if (zpVar3 != null) {
                                ipVar.OooO00o(zpVar3.OooO0Oo(), C1510it.OooO0O0("android.permission.WRITE_SETTINGS"), false);
                            } else {
                                C1907tw.OooOo00("task");
                                throw null;
                            }
                        } else {
                            C1907tw.OooOo00("pb");
                            throw null;
                        }
                    } else if (cqVar2 != null) {
                        AbstractC1471hp hpVar = cqVar2.OooOOo;
                        C1907tw.OooO0OO(hpVar);
                        AbstractC2119zp zpVar4 = this.OooO0o0;
                        if (zpVar4 != null) {
                            hpVar.OooO00o(zpVar4.OooO0Oo(), C1510it.OooO0O0("android.permission.WRITE_SETTINGS"));
                        } else {
                            C1907tw.OooOo00("task");
                            throw null;
                        }
                    } else {
                        C1907tw.OooOo00("pb");
                        throw null;
                    }
                } else {
                    C1907tw.OooOo00("pb");
                    throw null;
                }
            } else {
                C1907tw.OooOo00("pb");
                throw null;
            }
        }
    }

    public final void OooOOO0(C1295cq cqVar, AbstractC2119zp zpVar) {
        C1907tw.OooO0o0(cqVar, "permissionBuilder");
        C1907tw.OooO0o0(zpVar, "chainTask");
        this.OooO0Oo = cqVar;
        this.OooO0o0 = zpVar;
        this.OooO0oO.launch("android.permission.ACCESS_BACKGROUND_LOCATION");
    }

    public final void OooOOOo(C1295cq cqVar, AbstractC2119zp zpVar) {
        C1907tw.OooO0o0(cqVar, "permissionBuilder");
        C1907tw.OooO0o0(zpVar, "chainTask");
        this.OooO0Oo = cqVar;
        this.OooO0o0 = zpVar;
        if (Build.VERSION.SDK_INT >= 26) {
            Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
            intent.setData(Uri.parse(C1907tw.OooOO0o("package:", requireActivity().getPackageName())));
            this.OooOO0O.launch(intent);
            return;
        }
        OooO0oo();
    }

    public final void OooOOo(C1295cq cqVar, AbstractC2119zp zpVar) {
        C1907tw.OooO0o0(cqVar, "permissionBuilder");
        C1907tw.OooO0o0(zpVar, "chainTask");
        this.OooO0Oo = cqVar;
        this.OooO0o0 = zpVar;
        if (Build.VERSION.SDK_INT < 30 || Environment.isExternalStorageManager()) {
            OooO();
            return;
        }
        this.OooOO0.launch(new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"));
    }

    public final void OooOo(C1295cq cqVar, AbstractC2119zp zpVar) {
        C1907tw.OooO0o0(cqVar, "permissionBuilder");
        C1907tw.OooO0o0(zpVar, "chainTask");
        this.OooO0Oo = cqVar;
        this.OooO0o0 = zpVar;
        if (Build.VERSION.SDK_INT < 23 || Settings.System.canWrite(getContext())) {
            OooOO0o();
            return;
        }
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse(C1907tw.OooOO0o("package:", requireActivity().getPackageName())));
        this.OooO.launch(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OooOo00(C1295cq cqVar, Set<String> set, AbstractC2119zp zpVar) {
        C1907tw.OooO0o0(cqVar, "permissionBuilder");
        C1907tw.OooO0o0(set, "permissions");
        C1907tw.OooO0o0(zpVar, "chainTask");
        this.OooO0Oo = cqVar;
        this.OooO0o0 = zpVar;
        ActivityResultLauncher<String[]> activityResultLauncher = this.OooO0o;
        Object[] array = set.toArray(new String[0]);
        if (array != null) {
            activityResultLauncher.launch(array);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final void OooOo0O(C1295cq cqVar, AbstractC2119zp zpVar) {
        C1907tw.OooO0o0(cqVar, "permissionBuilder");
        C1907tw.OooO0o0(zpVar, "chainTask");
        this.OooO0Oo = cqVar;
        this.OooO0o0 = zpVar;
        if (Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(getContext())) {
            OooOO0O();
            return;
        }
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse(C1907tw.OooOO0o("package:", requireActivity().getPackageName())));
        this.OooO0oo.launch(intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (OooO0Oo()) {
            C1295cq cqVar = this.OooO0Oo;
            if (cqVar != null) {
                Dialog dialog = cqVar.OooO0o;
                if (dialog != null && dialog.isShowing()) {
                    dialog.dismiss();
                    return;
                }
                return;
            }
            C1907tw.OooOo00("pb");
            throw null;
        }
    }
}
