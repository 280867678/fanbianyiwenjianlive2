package com.yanzhenjie.permission.checker;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.provider.CalendarContract.Calendars;
import java.util.TimeZone;

class CalendarWriteTest implements PermissionTest {
    private static final String ACCOUNT = "permission@gmail.com";
    private static final String NAME = "PERMISSION";
    private ContentResolver mResolver;

    CalendarWriteTest(Context context) {
        this.mResolver = context.getContentResolver();
    }

    public boolean test() throws Throwable {
        String str = "LOCAL";
        String str2 = "account_type";
        String str3 = "account_name";
        String str4 = "account_name=?";
        String str5 = ACCOUNT;
        String str6 = NAME;
        try {
            TimeZone timeZone = TimeZone.getDefault();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str6);
            contentValues.put(str3, str5);
            contentValues.put(str2, str);
            contentValues.put("calendar_displayName", str6);
            contentValues.put("visible", Integer.valueOf(1));
            contentValues.put("calendar_color", Integer.valueOf(-16776961));
            contentValues.put("calendar_access_level", Integer.valueOf(700));
            contentValues.put("sync_events", Integer.valueOf(1));
            contentValues.put("calendar_timezone", timeZone.getID());
            contentValues.put("ownerAccount", str6);
            boolean z = false;
            contentValues.put("canOrganizerRespond", Integer.valueOf(0));
            if (ContentUris.parseId(this.mResolver.insert(Calendars.CONTENT_URI.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter(str3, str6).appendQueryParameter(str2, str).build(), contentValues)) > 0) {
                z = true;
            }
            this.mResolver.delete(Calendars.CONTENT_URI.buildUpon().build(), str4, new String[]{str5});
            return z;
        } catch (Throwable th) {
            this.mResolver.delete(Calendars.CONTENT_URI.buildUpon().build(), str4, new String[]{str5});
        }
    }
}
