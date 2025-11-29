package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract.Contacts;
import com.facebook.common.util.UriUtil;
import com.squareup.picasso.Picasso.LoadedFrom;
import com.squareup.picasso.RequestHandler.Result;
import java.io.IOException;
import java.io.InputStream;
import okio.Okio;

class ContactsPhotoRequestHandler extends RequestHandler {
    private static final int ID_CONTACT = 3;
    private static final int ID_DISPLAY_PHOTO = 4;
    private static final int ID_LOOKUP = 1;
    private static final int ID_THUMBNAIL = 2;
    private static final UriMatcher matcher = new UriMatcher(-1);
    private final Context context;

    static {
        String str = "com.android.contacts";
        matcher.addURI(str, "contacts/lookup/*/#", 1);
        matcher.addURI(str, "contacts/lookup/*", 1);
        matcher.addURI(str, "contacts/#/photo", 2);
        matcher.addURI(str, "contacts/#", 3);
        matcher.addURI(str, "display_photo/#", 4);
    }

    ContactsPhotoRequestHandler(Context context) {
        this.context = context;
    }

    public boolean canHandleRequest(Request request) {
        Uri uri = request.uri;
        return (UriUtil.LOCAL_CONTENT_SCHEME.equals(uri.getScheme()) && Contacts.CONTENT_URI.getHost().equals(uri.getHost()) && matcher.match(request.uri) != -1) ? true : null;
    }

    public Result load(Request request, int i) throws IOException {
        request = getInputStream(request);
        if (request == null) {
            return null;
        }
        return new Result(Okio.source(request), LoadedFrom.DISK);
    }

    private InputStream getInputStream(Request request) throws IOException {
        ContentResolver contentResolver = this.context.getContentResolver();
        request = request.uri;
        int match = matcher.match(request);
        if (match != 1) {
            if (match != 2) {
                if (match != 3) {
                    if (match != 4) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Invalid uri: ");
                        stringBuilder.append(request);
                        throw new IllegalStateException(stringBuilder.toString());
                    }
                }
            }
            return contentResolver.openInputStream(request);
        }
        request = Contacts.lookupContact(contentResolver, request);
        if (request == null) {
            return null;
        }
        return Contacts.openContactPhotoInputStream(contentResolver, request, true);
    }
}
