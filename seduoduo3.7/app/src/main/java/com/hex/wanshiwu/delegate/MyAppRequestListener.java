package com.hex.wanshiwu.delegate;

import android.content.Context;
import android.widget.Toast;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.remote.InstallResult;
import java.io.IOException;

/* loaded from: classes2.dex */
public class MyAppRequestListener implements VirtualCore.AppRequestListener {

    /* renamed from: a */
    public final Context f28558a;

    public MyAppRequestListener(Context context) {
        this.f28558a = context;
    }

    @Override // com.lody.virtual.client.core.VirtualCore.AppRequestListener
    public void onRequestInstall(String str) {
        Context context = this.f28558a;
        Toast.makeText(context, "Installing: " + str, 0).show();
        InstallResult installPackage = VirtualCore.get().installPackage(str, 4);
        if (installPackage.isSuccess) {
            try {
                VirtualCore.get().preOpt(installPackage.packageName);
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (installPackage.isUpdate) {
                Context context2 = this.f28558a;
                Toast.makeText(context2, "Update: " + installPackage.packageName + " success!", 0).show();
                return;
            }
            Context context3 = this.f28558a;
            Toast.makeText(context3, "Install: " + installPackage.packageName + " success!", 0).show();
            return;
        }
        Context context4 = this.f28558a;
        Toast.makeText(context4, "Install failed: " + installPackage.error, 0).show();
    }

    @Override // com.lody.virtual.client.core.VirtualCore.AppRequestListener
    public void onRequestUninstall(String str) {
        Context context = this.f28558a;
        Toast.makeText(context, "Uninstall: " + str, 0).show();
    }
}
