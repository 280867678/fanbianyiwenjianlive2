package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import com.permissionx.guolindev.R$drawable;
import com.permissionx.guolindev.R$string;
import com.permissionx.guolindev.R$style;
import com.permissionx.guolindev.databinding.PermissionxDefaultDialogLayoutBinding;
import com.permissionx.guolindev.databinding.PermissionxPermissionItemBinding;
import java.util.HashSet;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.util.lp */
/* loaded from: classes3.dex */
public final class DialogC1612lp extends AbstractDialogC1684np {
    public final int OooO;
    public final List<String> OooO0Oo;
    public final String OooO0o;
    public final String OooO0o0;
    public final String OooO0oO;
    public final int OooO0oo;
    public PermissionxDefaultDialogLayoutBinding OooOO0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC1612lp(Context context, List<String> list, String str, String str2, String str3, int i, int i2) {
        super(context, R$style.PermissionXDefaultDialog);
        C1907tw.OooO0o0(context, "context");
        C1907tw.OooO0o0(list, "permissions");
        C1907tw.OooO0o0(str, "message");
        C1907tw.OooO0o0(str2, "positiveText");
        this.OooO0Oo = list;
        this.OooO0o0 = str;
        this.OooO0o = str2;
        this.OooO0oO = str3;
        this.OooO0oo = i;
        this.OooO = i2;
    }

    @Override // com.google.android.exoplayer2.util.AbstractDialogC1684np
    public View OooO00o() {
        if (this.OooO0oO == null) {
            return null;
        }
        PermissionxDefaultDialogLayoutBinding permissionxDefaultDialogLayoutBinding = this.OooOO0;
        if (permissionxDefaultDialogLayoutBinding != null) {
            return permissionxDefaultDialogLayoutBinding.OooO0OO;
        }
        C1907tw.OooOo00("binding");
        throw null;
    }

    @Override // com.google.android.exoplayer2.util.AbstractDialogC1684np
    public List<String> OooO0O0() {
        return this.OooO0Oo;
    }

    @Override // com.google.android.exoplayer2.util.AbstractDialogC1684np
    public View OooO0OO() {
        PermissionxDefaultDialogLayoutBinding permissionxDefaultDialogLayoutBinding = this.OooOO0;
        if (permissionxDefaultDialogLayoutBinding != null) {
            Button button = permissionxDefaultDialogLayoutBinding.OooO0o;
            C1907tw.OooO0Oo(button, "binding.positiveBtn");
            return button;
        }
        C1907tw.OooOo00("binding");
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void OooO0Oo() {
        String str;
        HashSet hashSet = new HashSet();
        int i = Build.VERSION.SDK_INT;
        for (String str2 : this.OooO0Oo) {
            if (i < 29) {
                try {
                    str = getContext().getPackageManager().getPermissionInfo(str2, 0).group;
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                    str = null;
                }
            } else if (i == 29) {
                str = C1648mp.OooO0O0().get(str2);
            } else if (i == 30) {
                str = C1648mp.OooO0OO().get(str2);
            } else if (i == 31) {
                str = C1648mp.OooO0Oo().get(str2);
            } else {
                str = C1648mp.OooO0OO().get(str2);
            }
            if ((C1648mp.OooO00o().contains(str2) && !hashSet.contains(str2)) || (str != null && !hashSet.contains(str))) {
                LayoutInflater layoutInflater = getLayoutInflater();
                PermissionxDefaultDialogLayoutBinding permissionxDefaultDialogLayoutBinding = this.OooOO0;
                if (permissionxDefaultDialogLayoutBinding != null) {
                    PermissionxPermissionItemBinding inflate = PermissionxPermissionItemBinding.inflate(layoutInflater, permissionxDefaultDialogLayoutBinding.OooO0o0, false);
                    C1907tw.OooO0Oo(inflate, "inflate(layoutInflater, …permissionsLayout, false)");
                    switch (str2.hashCode()) {
                        case -2078357533:
                            if (str2.equals("android.permission.WRITE_SETTINGS")) {
                                inflate.OooO0OO.setText(getContext().getString(R$string.permissionx_write_settings));
                                inflate.OooO0O0.setImageResource(R$drawable.permissionx_ic_setting);
                                break;
                            }
                            TextView textView = inflate.OooO0OO;
                            Context context = getContext();
                            PackageManager packageManager = getContext().getPackageManager();
                            C1907tw.OooO0OO(str);
                            textView.setText(context.getString(packageManager.getPermissionGroupInfo(str, 0).labelRes));
                            inflate.OooO0O0.setImageResource(getContext().getPackageManager().getPermissionGroupInfo(str, 0).icon);
                            break;
                        case -1813079487:
                            if (str2.equals("android.permission.MANAGE_EXTERNAL_STORAGE")) {
                                inflate.OooO0OO.setText(getContext().getString(R$string.permissionx_manage_external_storage));
                                inflate.OooO0O0.setImageResource(R$drawable.permissionx_ic_storage);
                                break;
                            }
                            TextView textView2 = inflate.OooO0OO;
                            Context context2 = getContext();
                            PackageManager packageManager2 = getContext().getPackageManager();
                            C1907tw.OooO0OO(str);
                            textView2.setText(context2.getString(packageManager2.getPermissionGroupInfo(str, 0).labelRes));
                            inflate.OooO0O0.setImageResource(getContext().getPackageManager().getPermissionGroupInfo(str, 0).icon);
                            break;
                        case -1561629405:
                            if (str2.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                                inflate.OooO0OO.setText(getContext().getString(R$string.permissionx_system_alert_window));
                                inflate.OooO0O0.setImageResource(R$drawable.permissionx_ic_alert);
                                break;
                            }
                            TextView textView22 = inflate.OooO0OO;
                            Context context22 = getContext();
                            PackageManager packageManager22 = getContext().getPackageManager();
                            C1907tw.OooO0OO(str);
                            textView22.setText(context22.getString(packageManager22.getPermissionGroupInfo(str, 0).labelRes));
                            inflate.OooO0O0.setImageResource(getContext().getPackageManager().getPermissionGroupInfo(str, 0).icon);
                            break;
                        case 1777263169:
                            if (str2.equals("android.permission.REQUEST_INSTALL_PACKAGES")) {
                                inflate.OooO0OO.setText(getContext().getString(R$string.permissionx_request_install_packages));
                                inflate.OooO0O0.setImageResource(R$drawable.permissionx_ic_install);
                                break;
                            }
                            TextView textView222 = inflate.OooO0OO;
                            Context context222 = getContext();
                            PackageManager packageManager222 = getContext().getPackageManager();
                            C1907tw.OooO0OO(str);
                            textView222.setText(context222.getString(packageManager222.getPermissionGroupInfo(str, 0).labelRes));
                            inflate.OooO0O0.setImageResource(getContext().getPackageManager().getPermissionGroupInfo(str, 0).icon);
                            break;
                        case 2024715147:
                            if (str2.equals("android.permission.ACCESS_BACKGROUND_LOCATION")) {
                                inflate.OooO0OO.setText(getContext().getString(R$string.permissionx_access_background_location));
                                inflate.OooO0O0.setImageResource(R$drawable.permissionx_ic_location);
                                break;
                            }
                            TextView textView2222 = inflate.OooO0OO;
                            Context context2222 = getContext();
                            PackageManager packageManager2222 = getContext().getPackageManager();
                            C1907tw.OooO0OO(str);
                            textView2222.setText(context2222.getString(packageManager2222.getPermissionGroupInfo(str, 0).labelRes));
                            inflate.OooO0O0.setImageResource(getContext().getPackageManager().getPermissionGroupInfo(str, 0).icon);
                            break;
                        default:
                            TextView textView22222 = inflate.OooO0OO;
                            Context context22222 = getContext();
                            PackageManager packageManager22222 = getContext().getPackageManager();
                            C1907tw.OooO0OO(str);
                            textView22222.setText(context22222.getString(packageManager22222.getPermissionGroupInfo(str, 0).labelRes));
                            inflate.OooO0O0.setImageResource(getContext().getPackageManager().getPermissionGroupInfo(str, 0).icon);
                            break;
                    }
                    if (OooO0o0()) {
                        int i2 = this.OooO;
                        if (i2 != -1) {
                            inflate.OooO0O0.setColorFilter(i2, PorterDuff.Mode.SRC_ATOP);
                        }
                    } else {
                        int i3 = this.OooO0oo;
                        if (i3 != -1) {
                            inflate.OooO0O0.setColorFilter(i3, PorterDuff.Mode.SRC_ATOP);
                        }
                    }
                    PermissionxDefaultDialogLayoutBinding permissionxDefaultDialogLayoutBinding2 = this.OooOO0;
                    if (permissionxDefaultDialogLayoutBinding2 != null) {
                        permissionxDefaultDialogLayoutBinding2.OooO0o0.addView(inflate.getRoot());
                        if (str != null) {
                            str2 = str;
                        }
                        hashSet.add(str2);
                    } else {
                        C1907tw.OooOo00("binding");
                        throw null;
                    }
                } else {
                    C1907tw.OooOo00("binding");
                    throw null;
                }
            }
        }
    }

    public final boolean OooO0o() {
        PermissionxDefaultDialogLayoutBinding permissionxDefaultDialogLayoutBinding = this.OooOO0;
        if (permissionxDefaultDialogLayoutBinding != null) {
            return permissionxDefaultDialogLayoutBinding.OooO0o0.getChildCount() == 0;
        }
        C1907tw.OooOo00("binding");
        throw null;
    }

    public final boolean OooO0o0() {
        return (getContext().getResources().getConfiguration().uiMode & 48) == 32;
    }

    public final void OooO0oO() {
        PermissionxDefaultDialogLayoutBinding permissionxDefaultDialogLayoutBinding = this.OooOO0;
        if (permissionxDefaultDialogLayoutBinding != null) {
            permissionxDefaultDialogLayoutBinding.OooO0O0.setText(this.OooO0o0);
            PermissionxDefaultDialogLayoutBinding permissionxDefaultDialogLayoutBinding2 = this.OooOO0;
            if (permissionxDefaultDialogLayoutBinding2 != null) {
                permissionxDefaultDialogLayoutBinding2.OooO0o.setText(this.OooO0o);
                if (this.OooO0oO != null) {
                    PermissionxDefaultDialogLayoutBinding permissionxDefaultDialogLayoutBinding3 = this.OooOO0;
                    if (permissionxDefaultDialogLayoutBinding3 != null) {
                        permissionxDefaultDialogLayoutBinding3.OooO0Oo.setVisibility(0);
                        PermissionxDefaultDialogLayoutBinding permissionxDefaultDialogLayoutBinding4 = this.OooOO0;
                        if (permissionxDefaultDialogLayoutBinding4 != null) {
                            permissionxDefaultDialogLayoutBinding4.OooO0OO.setText(this.OooO0oO);
                        } else {
                            C1907tw.OooOo00("binding");
                            throw null;
                        }
                    } else {
                        C1907tw.OooOo00("binding");
                        throw null;
                    }
                } else {
                    PermissionxDefaultDialogLayoutBinding permissionxDefaultDialogLayoutBinding5 = this.OooOO0;
                    if (permissionxDefaultDialogLayoutBinding5 != null) {
                        permissionxDefaultDialogLayoutBinding5.OooO0Oo.setVisibility(8);
                    } else {
                        C1907tw.OooOo00("binding");
                        throw null;
                    }
                }
                if (OooO0o0()) {
                    int i = this.OooO;
                    if (i != -1) {
                        PermissionxDefaultDialogLayoutBinding permissionxDefaultDialogLayoutBinding6 = this.OooOO0;
                        if (permissionxDefaultDialogLayoutBinding6 != null) {
                            permissionxDefaultDialogLayoutBinding6.OooO0o.setTextColor(i);
                            PermissionxDefaultDialogLayoutBinding permissionxDefaultDialogLayoutBinding7 = this.OooOO0;
                            if (permissionxDefaultDialogLayoutBinding7 != null) {
                                permissionxDefaultDialogLayoutBinding7.OooO0OO.setTextColor(this.OooO);
                            } else {
                                C1907tw.OooOo00("binding");
                                throw null;
                            }
                        } else {
                            C1907tw.OooOo00("binding");
                            throw null;
                        }
                    }
                } else {
                    int i2 = this.OooO0oo;
                    if (i2 != -1) {
                        PermissionxDefaultDialogLayoutBinding permissionxDefaultDialogLayoutBinding8 = this.OooOO0;
                        if (permissionxDefaultDialogLayoutBinding8 != null) {
                            permissionxDefaultDialogLayoutBinding8.OooO0o.setTextColor(i2);
                            PermissionxDefaultDialogLayoutBinding permissionxDefaultDialogLayoutBinding9 = this.OooOO0;
                            if (permissionxDefaultDialogLayoutBinding9 != null) {
                                permissionxDefaultDialogLayoutBinding9.OooO0OO.setTextColor(this.OooO0oo);
                            } else {
                                C1907tw.OooOo00("binding");
                                throw null;
                            }
                        } else {
                            C1907tw.OooOo00("binding");
                            throw null;
                        }
                    }
                }
            } else {
                C1907tw.OooOo00("binding");
                throw null;
            }
        } else {
            C1907tw.OooOo00("binding");
            throw null;
        }
    }

    public final void OooO0oo() {
        int i = getContext().getResources().getDisplayMetrics().widthPixels;
        if (i < getContext().getResources().getDisplayMetrics().heightPixels) {
            Window window = getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                window.setGravity(17);
                attributes.width = (int) (i * 0.86d);
                window.setAttributes(attributes);
                return;
            }
            return;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            WindowManager.LayoutParams attributes2 = window2.getAttributes();
            window2.setGravity(17);
            attributes2.width = (int) (i * 0.6d);
            window2.setAttributes(attributes2);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PermissionxDefaultDialogLayoutBinding inflate = PermissionxDefaultDialogLayoutBinding.inflate(getLayoutInflater());
        C1907tw.OooO0Oo(inflate, "inflate(layoutInflater)");
        this.OooOO0 = inflate;
        if (inflate != null) {
            setContentView(inflate.getRoot());
            OooO0oO();
            OooO0Oo();
            OooO0oo();
            return;
        }
        C1907tw.OooOo00("binding");
        throw null;
    }
}
