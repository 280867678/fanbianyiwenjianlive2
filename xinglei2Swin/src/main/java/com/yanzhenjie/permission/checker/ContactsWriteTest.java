package com.yanzhenjie.permission.checker;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.database.Cursor;
import android.provider.ContactsContract.Data;
import android.provider.ContactsContract.RawContacts;

class ContactsWriteTest implements PermissionTest {
    private static final String DISPLAY_NAME = "PERMISSION";
    private ContentResolver mResolver;

    ContactsWriteTest(ContentResolver contentResolver) {
        this.mResolver = contentResolver;
    }

    public boolean test() throws Throwable {
        Cursor query = this.mResolver.query(Data.CONTENT_URI, new String[]{"raw_contact_id"}, "mimetype=? and data1=?", new String[]{"vnd.android.cursor.item/name", DISPLAY_NAME}, null);
        if (query == null) {
            return false;
        }
        if (query.moveToFirst()) {
            long j = query.getLong(0);
            query.close();
            return update(j);
        }
        query.close();
        return insert();
    }

    private boolean insert() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("raw_contact_id", Long.valueOf(ContentUris.parseId(this.mResolver.insert(RawContacts.CONTENT_URI, contentValues))));
        String str = DISPLAY_NAME;
        contentValues.put("data1", str);
        contentValues.put("data2", str);
        contentValues.put("mimetype", "vnd.android.cursor.item/name");
        return ContentUris.parseId(this.mResolver.insert(Data.CONTENT_URI, contentValues)) > 0;
    }

    private void delete(long j, long j2) {
        String[] strArr = new String[]{Long.toString(j)};
        j = "_id=?";
        this.mResolver.delete(RawContacts.CONTENT_URI, j, strArr);
        this.mResolver.delete(Data.CONTENT_URI, j, new String[]{Long.toString(j2)});
    }

    private boolean update(long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("raw_contact_id", Long.valueOf(j));
        j = DISPLAY_NAME;
        contentValues.put("data1", j);
        contentValues.put("data2", j);
        contentValues.put("mimetype", "vnd.android.cursor.item/name");
        return ContentUris.parseId(this.mResolver.insert(Data.CONTENT_URI, contentValues)) > 0 ? 1 : 0;
    }
}
