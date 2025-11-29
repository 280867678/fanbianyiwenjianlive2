package androidx.appcompat.widget;

import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.C0072R;
import androidx.core.content.ContextCompat;
import androidx.cursoradapter.widget.ResourceCursorAdapter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SuggestionsAdapter extends ResourceCursorAdapter implements View.OnClickListener {

    /* renamed from: m */
    public final SearchView f1274m;

    /* renamed from: n */
    public final SearchableInfo f1275n;

    /* renamed from: o */
    public final Context f1276o;

    /* renamed from: p */
    public final WeakHashMap<String, Drawable.ConstantState> f1277p;

    /* renamed from: q */
    public final int f1278q;

    /* renamed from: t */
    public ColorStateList f1281t;

    /* renamed from: r */
    public boolean f1279r = false;

    /* renamed from: s */
    public int f1280s = 1;

    /* renamed from: u */
    public int f1282u = -1;

    /* renamed from: v */
    public int f1283v = -1;

    /* renamed from: w */
    public int f1284w = -1;

    /* renamed from: x */
    public int f1285x = -1;

    /* renamed from: y */
    public int f1286y = -1;

    /* renamed from: z */
    public int f1287z = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class ChildViewCache {

        /* renamed from: a */
        public final TextView f1288a;

        /* renamed from: b */
        public final TextView f1289b;

        /* renamed from: c */
        public final ImageView f1290c;

        /* renamed from: d */
        public final ImageView f1291d;

        /* renamed from: e */
        public final ImageView f1292e;

        public ChildViewCache(View view) {
            this.f1288a = (TextView) view.findViewById(16908308);
            this.f1289b = (TextView) view.findViewById(16908309);
            this.f1290c = (ImageView) view.findViewById(16908295);
            this.f1291d = (ImageView) view.findViewById(16908296);
            this.f1292e = (ImageView) view.findViewById(C0072R.C0076id.edit_query);
        }
    }

    public SuggestionsAdapter(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f1274m = searchView;
        this.f1275n = searchableInfo;
        this.f1278q = searchView.getSuggestionCommitIconResId();
        this.f1276o = context;
        this.f1277p = weakHashMap;
    }

    /* renamed from: a */
    public void m41730a(int i) {
        this.f1280s = i;
    }

    @Override // androidx.cursoradapter.widget.ResourceCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
    /* renamed from: b */
    public View mo39156b(Context context, Cursor cursor, ViewGroup viewGroup) {
        View b = super.mo39156b(context, cursor, viewGroup);
        b.setTag(new ChildViewCache(b));
        ((ImageView) b.findViewById(C0072R.C0076id.edit_query)).setImageResource(this.f1278q);
        return b;
    }

    /* renamed from: c */
    public final Drawable m41715c(Cursor cursor) {
        int i = this.f1285x;
        if (i == -1) {
            return null;
        }
        Drawable b = m41717b(cursor.getString(i));
        return b != null ? b : m41716c();
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public CharSequence convertToString(Cursor cursor) {
        String a;
        String a2;
        if (cursor == null) {
            return null;
        }
        String a3 = m41726a(cursor, "suggest_intent_query");
        if (a3 != null) {
            return a3;
        }
        if (this.f1275n.shouldRewriteQueryFromData() && (a2 = m41726a(cursor, "suggest_intent_data")) != null) {
            return a2;
        }
        if (!this.f1275n.shouldRewriteQueryFromText() || (a = m41726a(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return a;
    }

    /* renamed from: d */
    public final Drawable m41714d(Cursor cursor) {
        int i = this.f1286y;
        if (i == -1) {
            return null;
        }
        return m41717b(cursor.getString(i));
    }

    /* renamed from: e */
    public final void m41713e(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras == null || extras.getBoolean("in_progress")) {
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View a = mo39157a(this.f1276o, mo39160a(), viewGroup);
            if (a != null) {
                ((ChildViewCache) a.getTag()).f1288a.setText(e.toString());
            }
            return a;
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View b = mo39156b(this.f1276o, mo39160a(), viewGroup);
            if (b != null) {
                ((ChildViewCache) b.getTag()).f1288a.setText(e.toString());
            }
            return b;
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        m41713e(mo39160a());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        m41713e(mo39160a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f1274m.m41763b((CharSequence) tag);
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    /* renamed from: a */
    public Cursor mo39158a(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (this.f1274m.getVisibility() == 0 && this.f1274m.getWindowVisibility() == 0) {
            try {
                Cursor a = m41729a(this.f1275n, charSequence2, 50);
                if (a != null) {
                    a.getCount();
                    return a;
                }
            } catch (RuntimeException e) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e);
            }
        }
        return null;
    }

    /* renamed from: b */
    public final CharSequence m41718b(CharSequence charSequence) {
        if (this.f1281t == null) {
            TypedValue typedValue = new TypedValue();
            this.f1276o.getTheme().resolveAttribute(C0072R.attr.textColorSearchUrl, typedValue, true);
            this.f1281t = this.f1276o.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f1281t, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    /* renamed from: c */
    public final Drawable m41716c() {
        Drawable b = m41720b(this.f1275n.getSearchActivity());
        return b != null ? b : this.f1276o.getPackageManager().getDefaultActivityIcon();
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    /* renamed from: a */
    public void mo39159a(Cursor cursor) {
        if (this.f1279r) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.mo39159a(cursor);
            if (cursor != null) {
                this.f1282u = cursor.getColumnIndex("suggest_text_1");
                this.f1283v = cursor.getColumnIndex("suggest_text_2");
                this.f1284w = cursor.getColumnIndex("suggest_text_2_url");
                this.f1285x = cursor.getColumnIndex("suggest_icon_1");
                this.f1286y = cursor.getColumnIndex("suggest_icon_2");
                this.f1287z = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e);
        }
    }

    /* renamed from: b */
    public final Drawable m41717b(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f1276o.getPackageName() + "/" + parseInt;
            Drawable a = m41722a(str2);
            if (a != null) {
                return a;
            }
            Drawable c = ContextCompat.m40140c(this.f1276o, parseInt);
            m41721a(str2, c);
            return c;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable a2 = m41722a(str);
            if (a2 != null) {
                return a2;
            }
            Drawable a3 = m41725a(Uri.parse(str));
            m41721a(str, a3);
            return a3;
        }
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter
    /* renamed from: a */
    public void mo39154a(View view, Context context, Cursor cursor) {
        CharSequence charSequence;
        ChildViewCache childViewCache = (ChildViewCache) view.getTag();
        int i = this.f1287z;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (childViewCache.f1288a != null) {
            m41723a(childViewCache.f1288a, m41727a(cursor, this.f1282u));
        }
        if (childViewCache.f1289b != null) {
            String a = m41727a(cursor, this.f1284w);
            if (a != null) {
                charSequence = m41718b((CharSequence) a);
            } else {
                charSequence = m41727a(cursor, this.f1283v);
            }
            if (TextUtils.isEmpty(charSequence)) {
                TextView textView = childViewCache.f1288a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    childViewCache.f1288a.setMaxLines(2);
                }
            } else {
                TextView textView2 = childViewCache.f1288a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    childViewCache.f1288a.setMaxLines(1);
                }
            }
            m41723a(childViewCache.f1289b, charSequence);
        }
        ImageView imageView = childViewCache.f1290c;
        if (imageView != null) {
            m41724a(imageView, m41715c(cursor), 4);
        }
        ImageView imageView2 = childViewCache.f1291d;
        if (imageView2 != null) {
            m41724a(imageView2, m41714d(cursor), 8);
        }
        int i3 = this.f1280s;
        if (i3 == 2 || (i3 == 1 && (i2 & 1) != 0)) {
            childViewCache.f1292e.setVisibility(0);
            childViewCache.f1292e.setTag(childViewCache.f1288a.getText());
            childViewCache.f1292e.setOnClickListener(this);
            return;
        }
        childViewCache.f1292e.setVisibility(8);
    }

    /* renamed from: b */
    public final Drawable m41720b(ComponentName componentName) {
        String flattenToShortString = componentName.flattenToShortString();
        Drawable.ConstantState constantState = null;
        if (this.f1277p.containsKey(flattenToShortString)) {
            Drawable.ConstantState constantState2 = this.f1277p.get(flattenToShortString);
            if (constantState2 == null) {
                return null;
            }
            return constantState2.newDrawable(this.f1276o.getResources());
        }
        Drawable a = m41728a(componentName);
        if (a != null) {
            constantState = a.getConstantState();
        }
        this.f1277p.put(flattenToShortString, constantState);
        return a;
    }

    /* renamed from: b */
    public Drawable m41719b(Uri uri) throws FileNotFoundException {
        int parseInt;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            try {
                Resources resourcesForApplication = this.f1276o.getPackageManager().getResourcesForApplication(authority);
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments != null) {
                    int size = pathSegments.size();
                    if (size == 1) {
                        try {
                            parseInt = Integer.parseInt(pathSegments.get(0));
                        } catch (NumberFormatException unused) {
                            throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                        }
                    } else if (size == 2) {
                        parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
                    } else {
                        throw new FileNotFoundException("More than two path segments: " + uri);
                    }
                    if (parseInt != 0) {
                        return resourcesForApplication.getDrawable(parseInt);
                    }
                    throw new FileNotFoundException("No resource found for: " + uri);
                }
                throw new FileNotFoundException("No path: " + uri);
            } catch (PackageManager.NameNotFoundException unused2) {
                throw new FileNotFoundException("No package found for authority: " + uri);
            }
        } else {
            throw new FileNotFoundException("No authority: " + uri);
        }
    }

    /* renamed from: a */
    public final void m41723a(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    /* renamed from: a */
    public final void m41724a(ImageView imageView, Drawable drawable, int i) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    /* renamed from: a */
    public final Drawable m41725a(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return m41719b(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            } else {
                InputStream openInputStream = this.f1276o.getContentResolver().openInputStream(uri);
                if (openInputStream != null) {
                    Drawable createFromStream = Drawable.createFromStream(openInputStream, null);
                    try {
                        openInputStream.close();
                    } catch (IOException e) {
                        Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e);
                    }
                    return createFromStream;
                }
                throw new FileNotFoundException("Failed to open " + uri);
            }
        } catch (FileNotFoundException e2) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e2.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e2.getMessage());
        return null;
    }

    /* renamed from: a */
    public final Drawable m41722a(String str) {
        Drawable.ConstantState constantState = this.f1277p.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    /* renamed from: a */
    public final void m41721a(String str, Drawable drawable) {
        if (drawable != null) {
            this.f1277p.put(str, drawable.getConstantState());
        }
    }

    /* renamed from: a */
    public final Drawable m41728a(ComponentName componentName) {
        PackageManager packageManager = this.f1276o.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("SuggestionsAdapter", e.toString());
            return null;
        }
    }

    /* renamed from: a */
    public static String m41726a(Cursor cursor, String str) {
        return m41727a(cursor, cursor.getColumnIndex(str));
    }

    /* renamed from: a */
    public static String m41727a(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e);
            return null;
        }
    }

    /* renamed from: a */
    public Cursor m41729a(SearchableInfo searchableInfo, String str, int i) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i > 0) {
            fragment.appendQueryParameter("limit", String.valueOf(i));
        }
        return this.f1276o.getContentResolver().query(fragment.build(), null, suggestSelection, strArr2, null);
    }
}
