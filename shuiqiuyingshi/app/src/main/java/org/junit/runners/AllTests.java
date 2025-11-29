package org.repackage.com.vivo.identifier;

import android.database.ContentObserver;
import android.util.Log;

/* loaded from: classes5.dex */
public class IdentifierIdObserver extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5351a = "VMS_IDLG_SDK_Observer";

    /* renamed from: b  reason: collision with root package name */
    private String f5352b;
    private int c;
    private IdentifierIdClient d;

    public IdentifierIdObserver(IdentifierIdClient identifierIdClient, int i, String str) {
        super(null);
        this.d = identifierIdClient;
        this.c = i;
        this.f5352b = str;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        IdentifierIdClient identifierIdClient = this.d;
        if (identifierIdClient != null) {
            identifierIdClient.a(this.c, this.f5352b);
        } else {
            Log.e(f5351a, "mIdentifierIdClient is null");
        }
    }
}
