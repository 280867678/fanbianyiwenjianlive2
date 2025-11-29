package com.one.cucumber.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.one.cucumber.utils.C10620ad;

/* loaded from: classes4.dex */
public class DeviceIdProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public int delete(@AbstractC0208af Uri uri, @AbstractC0209ag String str, @AbstractC0209ag String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @AbstractC0209ag
    public Uri insert(@AbstractC0208af Uri uri, @AbstractC0209ag ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return false;
    }

    @Override // android.content.ContentProvider
    @AbstractC0209ag
    public Cursor query(@AbstractC0208af Uri uri, @AbstractC0209ag String[] strArr, @AbstractC0209ag String str, @AbstractC0209ag String[] strArr2, @AbstractC0209ag String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@AbstractC0208af Uri uri, @AbstractC0209ag ContentValues contentValues, @AbstractC0209ag String str, @AbstractC0209ag String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @AbstractC0209ag
    public String getType(@AbstractC0208af Uri uri) {
        return C10620ad.m36684a();
    }
}
