package androidx.appcompat.widget;

import android.annotation.SuppressLint;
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
import androidx.appcompat.C0060R;
import androidx.core.content.ContextCompat;
import androidx.p014c.p015a.ResourceCursorAdapter;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

@SuppressLint({"RestrictedAPI"})
/* renamed from: androidx.appcompat.widget.z */
/* loaded from: classes.dex */
class SuggestionsAdapter extends ResourceCursorAdapter implements View.OnClickListener {

    /* renamed from: a */
    static final int f1722a = 0;

    /* renamed from: b */
    static final int f1723b = 1;

    /* renamed from: c */
    static final int f1724c = 2;

    /* renamed from: d */
    static final int f1725d = -1;

    /* renamed from: p */
    private static final boolean f1726p = false;

    /* renamed from: q */
    private static final String f1727q = "SuggestionsAdapter";

    /* renamed from: r */
    private static final int f1728r = 50;

    /* renamed from: s */
    private final SearchView f1735s;

    /* renamed from: t */
    private final SearchableInfo f1736t;

    /* renamed from: u */
    private final Context f1737u;

    /* renamed from: v */
    private final WeakHashMap<String, Drawable.ConstantState> f1738v;

    /* renamed from: w */
    private final int f1739w;

    /* renamed from: z */
    private ColorStateList f1742z;

    /* renamed from: x */
    private boolean f1740x = false;

    /* renamed from: y */
    private int f1741y = 1;

    /* renamed from: A */
    private int f1729A = -1;

    /* renamed from: B */
    private int f1730B = -1;

    /* renamed from: C */
    private int f1731C = -1;

    /* renamed from: D */
    private int f1732D = -1;

    /* renamed from: E */
    private int f1733E = -1;

    /* renamed from: F */
    private int f1734F = -1;

    @Override // androidx.p014c.p015a.CursorAdapter, android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    public SuggestionsAdapter(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), (Cursor) null, true);
        this.f1735s = searchView;
        this.f1736t = searchableInfo;
        this.f1739w = searchView.getSuggestionCommitIconResId();
        this.f1737u = context;
        this.f1738v = weakHashMap;
    }

    /* renamed from: a */
    public void m42340a(int i) {
        this.f1741y = i;
    }

    /* renamed from: a */
    public int m42341a() {
        return this.f1741y;
    }

    @Override // androidx.p014c.p015a.CursorAdapter, androidx.p014c.p015a.CursorFilter.AbstractC0298a
    /* renamed from: a */
    public Cursor mo42166a(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (this.f1735s.getVisibility() != 0 || this.f1735s.getWindowVisibility() != 0) {
            return null;
        }
        try {
            Cursor a = m42339a(this.f1736t, charSequence2, 50);
            if (a != null) {
                a.getCount();
                return a;
            }
        } catch (RuntimeException e) {
            Log.w(f1727q, "Search suggestions query threw an exception.", e);
        }
        return null;
    }

    /* renamed from: b */
    public void m42330b() {
        mo42167a((Cursor) null);
        this.f1740x = true;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        m42325d(mo42165c());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        m42325d(mo42165c());
    }

    /* renamed from: d */
    private void m42325d(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null && !extras.getBoolean("in_progress")) {
        }
    }

    @Override // androidx.p014c.p015a.CursorAdapter, androidx.p014c.p015a.CursorFilter.AbstractC0298a
    /* renamed from: a */
    public void mo42167a(Cursor cursor) {
        if (this.f1740x) {
            Log.w(f1727q, "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.mo42167a(cursor);
            if (cursor != null) {
                this.f1729A = cursor.getColumnIndex("suggest_text_1");
                this.f1730B = cursor.getColumnIndex("suggest_text_2");
                this.f1731C = cursor.getColumnIndex("suggest_text_2_url");
                this.f1732D = cursor.getColumnIndex("suggest_icon_1");
                this.f1733E = cursor.getColumnIndex("suggest_icon_2");
                this.f1734F = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            Log.e(f1727q, "error changing cursor and caching columns", e);
        }
    }

    @Override // androidx.p014c.p015a.ResourceCursorAdapter, androidx.p014c.p015a.CursorAdapter
    /* renamed from: a */
    public View mo42164a(Context context, Cursor cursor, ViewGroup viewGroup) {
        View a = super.mo42164a(context, cursor, viewGroup);
        a.setTag(new C0278a(a));
        ((ImageView) a.findViewById(C0060R.C0062id.edit_query)).setImageResource(this.f1739w);
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SuggestionsAdapter.java */
    /* renamed from: androidx.appcompat.widget.z$a */
    /* loaded from: classes.dex */
    public static final class C0278a {

        /* renamed from: a */
        public final TextView f1743a;

        /* renamed from: b */
        public final TextView f1744b;

        /* renamed from: c */
        public final ImageView f1745c;

        /* renamed from: d */
        public final ImageView f1746d;

        /* renamed from: e */
        public final ImageView f1747e;

        public C0278a(View view) {
            this.f1743a = (TextView) view.findViewById(16908308);
            this.f1744b = (TextView) view.findViewById(16908309);
            this.f1745c = (ImageView) view.findViewById(16908295);
            this.f1746d = (ImageView) view.findViewById(16908296);
            this.f1747e = (ImageView) view.findViewById(C0060R.C0062id.edit_query);
        }
    }

    @Override // androidx.p014c.p015a.CursorAdapter
    /* renamed from: a */
    public void mo42156a(View view, Context context, Cursor cursor) {
        CharSequence charSequence;
        C0278a aVar = (C0278a) view.getTag();
        int i = this.f1734F;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (aVar.f1743a != null) {
            m42333a(aVar.f1743a, m42337a(cursor, this.f1729A));
        }
        if (aVar.f1744b != null) {
            String a = m42337a(cursor, this.f1731C);
            if (a != null) {
                charSequence = m42327b((CharSequence) a);
            } else {
                charSequence = m42337a(cursor, this.f1730B);
            }
            if (TextUtils.isEmpty(charSequence)) {
                if (aVar.f1743a != null) {
                    aVar.f1743a.setSingleLine(false);
                    aVar.f1743a.setMaxLines(2);
                }
            } else if (aVar.f1743a != null) {
                aVar.f1743a.setSingleLine(true);
                aVar.f1743a.setMaxLines(1);
            }
            m42333a(aVar.f1744b, charSequence);
        }
        if (aVar.f1745c != null) {
            m42334a(aVar.f1745c, m42324e(cursor), 4);
        }
        if (aVar.f1746d != null) {
            m42334a(aVar.f1746d, m42322f(cursor), 8);
        }
        int i3 = this.f1741y;
        if (i3 == 2 || (i3 == 1 && (i2 & 1) != 0)) {
            aVar.f1747e.setVisibility(0);
            aVar.f1747e.setTag(aVar.f1743a.getText());
            aVar.f1747e.setOnClickListener(this);
            return;
        }
        aVar.f1747e.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f1735s.m42864a((CharSequence) tag);
        }
    }

    /* renamed from: b */
    private CharSequence m42327b(CharSequence charSequence) {
        if (this.f1742z == null) {
            TypedValue typedValue = new TypedValue();
            this.f1841h.getTheme().resolveAttribute(C0060R.attr.textColorSearchUrl, typedValue, true);
            this.f1742z = this.f1841h.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f1742z, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    /* renamed from: a */
    private void m42333a(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    /* renamed from: e */
    private Drawable m42324e(Cursor cursor) {
        int i = this.f1732D;
        if (i == -1) {
            return null;
        }
        Drawable a = m42332a(cursor.getString(i));
        return a != null ? a : m42323f();
    }

    /* renamed from: f */
    private Drawable m42322f(Cursor cursor) {
        int i = this.f1733E;
        if (i == -1) {
            return null;
        }
        return m42332a(cursor.getString(i));
    }

    /* renamed from: a */
    private void m42334a(ImageView imageView, Drawable drawable, int i) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    @Override // androidx.p014c.p015a.CursorAdapter, androidx.p014c.p015a.CursorFilter.AbstractC0298a
    /* renamed from: b */
    public CharSequence mo42150b(Cursor cursor) {
        String a;
        String a2;
        if (cursor == null) {
            return null;
        }
        String a3 = m42336a(cursor, "suggest_intent_query");
        if (a3 != null) {
            return a3;
        }
        if (this.f1736t.shouldRewriteQueryFromData() && (a2 = m42336a(cursor, "suggest_intent_data")) != null) {
            return a2;
        }
        if (!this.f1736t.shouldRewriteQueryFromText() || (a = m42336a(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return a;
    }

    @Override // androidx.p014c.p015a.CursorAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w(f1727q, "Search suggestions cursor threw exception.", e);
            View a = mo42164a(this.f1841h, this.f1840g, viewGroup);
            if (a != null) {
                ((C0278a) a.getTag()).f1743a.setText(e.toString());
            }
            return a;
        }
    }

    @Override // androidx.p014c.p015a.CursorAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w(f1727q, "Search suggestions cursor threw exception.", e);
            View b = mo42162b(this.f1841h, this.f1840g, viewGroup);
            if (b != null) {
                ((C0278a) b.getTag()).f1743a.setText(e.toString());
            }
            return b;
        }
    }

    /* renamed from: a */
    private Drawable m42332a(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f1737u.getPackageName() + "/" + parseInt;
            Drawable b = m42326b(str2);
            if (b != null) {
                return b;
            }
            Drawable a = ContextCompat.m39737a(this.f1737u, parseInt);
            m42331a(str2, a);
            return a;
        } catch (Resources.NotFoundException unused) {
            Log.w(f1727q, "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable b2 = m42326b(str);
            if (b2 != null) {
                return b2;
            }
            Drawable b3 = m42328b(Uri.parse(str));
            m42331a(str, b3);
            return b3;
        }
    }

    /* renamed from: b */
    private Drawable m42328b(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return m42335a(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            } else {
                InputStream openInputStream = this.f1737u.getContentResolver().openInputStream(uri);
                if (openInputStream != null) {
                    Drawable createFromStream = Drawable.createFromStream(openInputStream, null);
                    try {
                        openInputStream.close();
                    } catch (IOException e) {
                        Log.e(f1727q, "Error closing icon stream for " + uri, e);
                    }
                    return createFromStream;
                }
                throw new FileNotFoundException("Failed to open " + uri);
            }
        } catch (FileNotFoundException e2) {
            Log.w(f1727q, "Icon not found: " + uri + ", " + e2.getMessage());
            return null;
        }
        Log.w(f1727q, "Icon not found: " + uri + ", " + e2.getMessage());
        return null;
    }

    /* renamed from: b */
    private Drawable m42326b(String str) {
        Drawable.ConstantState constantState = this.f1738v.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    /* renamed from: a */
    private void m42331a(String str, Drawable drawable) {
        if (drawable != null) {
            this.f1738v.put(str, drawable.getConstantState());
        }
    }

    /* renamed from: f */
    private Drawable m42323f() {
        Drawable a = m42338a(this.f1736t.getSearchActivity());
        return a != null ? a : this.f1841h.getPackageManager().getDefaultActivityIcon();
    }

    /* renamed from: a */
    private Drawable m42338a(ComponentName componentName) {
        String flattenToShortString = componentName.flattenToShortString();
        Drawable.ConstantState constantState = null;
        if (this.f1738v.containsKey(flattenToShortString)) {
            Drawable.ConstantState constantState2 = this.f1738v.get(flattenToShortString);
            if (constantState2 == null) {
                return null;
            }
            return constantState2.newDrawable(this.f1737u.getResources());
        }
        Drawable b = m42329b(componentName);
        if (b != null) {
            constantState = b.getConstantState();
        }
        this.f1738v.put(flattenToShortString, constantState);
        return b;
    }

    /* renamed from: b */
    private Drawable m42329b(ComponentName componentName) {
        PackageManager packageManager = this.f1841h.getPackageManager();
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
            Log.w(f1727q, "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            Log.w(f1727q, e.toString());
            return null;
        }
    }

    /* renamed from: a */
    public static String m42336a(Cursor cursor, String str) {
        return m42337a(cursor, cursor.getColumnIndex(str));
    }

    /* renamed from: a */
    private static String m42337a(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception e) {
            Log.e(f1727q, "unexpected error retrieving valid column from cursor, did the remote process die?", e);
            return null;
        }
    }

    /* renamed from: a */
    Drawable m42335a(Uri uri) throws FileNotFoundException {
        int parseInt;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            try {
                Resources resourcesForApplication = this.f1841h.getPackageManager().getResourcesForApplication(authority);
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
    Cursor m42339a(SearchableInfo searchableInfo, String str, int i) {
        String suggestAuthority;
        String[] strArr;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme(FirebaseAnalytics.C4375b.f24926N).authority(suggestAuthority).query("").fragment("");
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
            strArr = null;
        }
        if (i > 0) {
            fragment.appendQueryParameter("limit", String.valueOf(i));
        }
        return this.f1841h.getContentResolver().query(fragment.build(), null, suggestSelection, strArr, null);
    }
}
