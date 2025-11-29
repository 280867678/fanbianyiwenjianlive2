package com.yanzhenjie.permission.checker;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.provider.VoicemailContract.Voicemails;
import android.text.TextUtils;
import com.seven.movie.hotfix.pack.axmleditor.editor.XEditor;

class AddVoicemailTest implements PermissionTest {
    private ContentResolver mResolver;

    AddVoicemailTest(Context context) {
        this.mResolver = context.getContentResolver();
    }

    public boolean test() throws Throwable {
        String str = XEditor.NODE_PREMISSION;
        boolean z = true;
        try {
            Uri uri = Voicemails.CONTENT_URI;
            ContentValues contentValues = new ContentValues();
            contentValues.put("date", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("number", "1");
            contentValues.put("duration", Integer.valueOf(1));
            contentValues.put("source_package", str);
            contentValues.put("source_data", str);
            contentValues.put("is_read", Integer.valueOf(0));
            long parseId = ContentUris.parseId(this.mResolver.insert(uri, contentValues));
            if (this.mResolver.delete(uri, "_id=?", new String[]{Long.toString(parseId)}) <= 0) {
                z = false;
            }
            return z;
        } catch (Exception e) {
            Object message = e.getMessage();
            if (TextUtils.isEmpty(message)) {
                return false;
            }
            return message.toLowerCase().contains("add_voicemail") ^ true;
        }
    }
}
