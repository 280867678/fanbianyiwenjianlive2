package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.SearchManager;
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
    static final int f1729a = 0;

    /* renamed from: b */
    static final int f1730b = 1;

    /* renamed from: c */
    static final int f1731c = 2;

    /* renamed from: d */
    static final int f1732d = -1;

    /* renamed from: p */
    private static final boolean f1733p = false;

    /* renamed from: q */
    private static final String f1734q = "SuggestionsAdapter";

    /* renamed from: r */
    private static final int f1735r = 50;

    /* renamed from: A */
    private ColorStateList f1736A;

    /* renamed from: t */
    private final SearchView f1744t;

    /* renamed from: u */
    private final SearchableInfo f1745u;

    /* renamed from: v */
    private final Context f1746v;

    /* renamed from: w */
    private final WeakHashMap<String, Drawable.ConstantState> f1747w;

    /* renamed from: x */
    private final int f1748x;

    /* renamed from: y */
    private boolean f1749y = false;

    /* renamed from: z */
    private int f1750z = 1;

    /* renamed from: B */
    private int f1737B = -1;

    /* renamed from: C */
    private int f1738C = -1;

    /* renamed from: D */
    private int f1739D = -1;

    /* renamed from: E */
    private int f1740E = -1;

    /* renamed from: F */
    private int f1741F = -1;

    /* renamed from: G */
    private int f1742G = -1;

    /* renamed from: s */
    private final SearchManager f1743s = (SearchManager) this.f1849h.getSystemService(FirebaseAnalytics.C4011a.f22877q);

    @Override // androidx.p014c.p015a.CursorAdapter, android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    public SuggestionsAdapter(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), (Cursor) null, true);
        this.f1744t = searchView;
        this.f1745u = searchableInfo;
        this.f1748x = searchView.getSuggestionCommitIconResId();
        this.f1746v = context;
        this.f1747w = weakHashMap;
    }

    /* renamed from: a */
    public void m37418a(int i) {
        this.f1750z = i;
    }

    /* renamed from: a */
    public int m37419a() {
        return this.f1750z;
    }

    @Override // androidx.p014c.p015a.CursorAdapter, androidx.p014c.p015a.CursorFilter.AbstractC0293a
    /* renamed from: a */
    public Cursor mo37244a(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (this.f1744t.getVisibility() != 0 || this.f1744t.getWindowVisibility() != 0) {
            return null;
        }
        try {
            Cursor a = m37417a(this.f1745u, charSequence2, 50);
            if (a != null) {
                a.getCount();
                return a;
            }
        } catch (RuntimeException e) {
            Log.w(f1734q, "Search suggestions query threw an exception.", e);
        }
        return null;
    }

    /* renamed from: b */
    public void m37408b() {
        mo37245a((Cursor) null);
        this.f1749y = true;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        m37403d(mo37243c());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        m37403d(mo37243c());
    }

    /* renamed from: d */
    private void m37403d(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null && !extras.getBoolean("in_progress")) {
        }
    }

    @Override // androidx.p014c.p015a.CursorAdapter, androidx.p014c.p015a.CursorFilter.AbstractC0293a
    /* renamed from: a */
    public void mo37245a(Cursor cursor) {
        if (this.f1749y) {
            Log.w(f1734q, "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.mo37245a(cursor);
            if (cursor != null) {
                this.f1737B = cursor.getColumnIndex("suggest_text_1");
                this.f1738C = cursor.getColumnIndex("suggest_text_2");
                this.f1739D = cursor.getColumnIndex("suggest_text_2_url");
                this.f1740E = cursor.getColumnIndex("suggest_icon_1");
                this.f1741F = cursor.getColumnIndex("suggest_icon_2");
                this.f1742G = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            Log.e(f1734q, "error changing cursor and caching columns", e);
        }
    }

    @Override // androidx.p014c.p015a.ResourceCursorAdapter, androidx.p014c.p015a.CursorAdapter
    /* renamed from: a */
    public View mo37242a(Context context, Cursor cursor, ViewGroup viewGroup) {
        View a = super.mo37242a(context, cursor, viewGroup);
        a.setTag(new C0273a(a));
        ((ImageView) a.findViewById(C0060R.C0062id.edit_query)).setImageResource(this.f1748x);
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SuggestionsAdapter.java */
    /* renamed from: androidx.appcompat.widget.z$a */
    /* loaded from: classes.dex */
    public static final class C0273a {

        /* renamed from: a */
        public final TextView f1751a;

        /* renamed from: b */
        public final TextView f1752b;

        /* renamed from: c */
        public final ImageView f1753c;

        /* renamed from: d */
        public final ImageView f1754d;

        /* renamed from: e */
        public final ImageView f1755e;

        public C0273a(View view) {
            this.f1751a = (TextView) view.findViewById(16908308);
            this.f1752b = (TextView) view.findViewById(16908309);
            this.f1753c = (ImageView) view.findViewById(16908295);
            this.f1754d = (ImageView) view.findViewById(16908296);
            this.f1755e = (ImageView) view.findViewById(C0060R.C0062id.edit_query);
        }
    }

    @Override // androidx.p014c.p015a.CursorAdapter
    /* renamed from: a */
    public void mo37234a(View view, Context context, Cursor cursor) {
        CharSequence charSequence;
        C0273a aVar = (C0273a) view.getTag();
        int i = this.f1742G;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (aVar.f1751a != null) {
            m37411a(aVar.f1751a, m37415a(cursor, this.f1737B));
        }
        if (aVar.f1752b != null) {
            String a = m37415a(cursor, this.f1739D);
            if (a != null) {
                charSequence = m37405b((CharSequence) a);
            } else {
                charSequence = m37415a(cursor, this.f1738C);
            }
            if (TextUtils.isEmpty(charSequence)) {
                if (aVar.f1751a != null) {
                    aVar.f1751a.setSingleLine(false);
                    aVar.f1751a.setMaxLines(2);
                }
            } else if (aVar.f1751a != null) {
                aVar.f1751a.setSingleLine(true);
                aVar.f1751a.setMaxLines(1);
            }
            m37411a(aVar.f1752b, charSequence);
        }
        if (aVar.f1753c != null) {
            m37412a(aVar.f1753c, m37402e(cursor), 4);
        }
        if (aVar.f1754d != null) {
            m37412a(aVar.f1754d, m37401f(cursor), 8);
        }
        int i3 = this.f1750z;
        if (i3 == 2 || (i3 == 1 && (i2 & 1) != 0)) {
            aVar.f1755e.setVisibility(0);
            aVar.f1755e.setTag(aVar.f1751a.getText());
            aVar.f1755e.setOnClickListener(this);
            return;
        }
        aVar.f1755e.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f1744t.m37941a((CharSequence) tag);
        }
    }

    /* renamed from: b */
    private CharSequence m37405b(CharSequence charSequence) {
        if (this.f1736A == null) {
            TypedValue typedValue = new TypedValue();
            this.f1849h.getTheme().resolveAttribute(C0060R.attr.textColorSearchUrl, typedValue, true);
            this.f1736A = this.f1849h.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f1736A, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    /* renamed from: a */
    private void m37411a(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    /* renamed from: e */
    private Drawable m37402e(Cursor cursor) {
        int i = this.f1740E;
        if (i == -1) {
            return null;
        }
        Drawable a = m37410a(cursor.getString(i));
        return a != null ? a : m37400g(cursor);
    }

    /* renamed from: f */
    private Drawable m37401f(Cursor cursor) {
        int i = this.f1741F;
        if (i == -1) {
            return null;
        }
        return m37410a(cursor.getString(i));
    }

    /* renamed from: a */
    private void m37412a(ImageView imageView, Drawable drawable, int i) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    @Override // androidx.p014c.p015a.CursorAdapter, androidx.p014c.p015a.CursorFilter.AbstractC0293a
    /* renamed from: b */
    public CharSequence mo37228b(Cursor cursor) {
        String a;
        String a2;
        if (cursor == null) {
            return null;
        }
        String a3 = m37414a(cursor, "suggest_intent_query");
        if (a3 != null) {
            return a3;
        }
        if (this.f1745u.shouldRewriteQueryFromData() && (a2 = m37414a(cursor, "suggest_intent_data")) != null) {
            return a2;
        }
        if (!this.f1745u.shouldRewriteQueryFromText() || (a = m37414a(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return a;
    }

    @Override // androidx.p014c.p015a.CursorAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w(f1734q, "Search suggestions cursor threw exception.", e);
            View a = mo37242a(this.f1849h, this.f1848g, viewGroup);
            if (a != null) {
                ((C0273a) a.getTag()).f1751a.setText(e.toString());
            }
            return a;
        }
    }

    @Override // androidx.p014c.p015a.CursorAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w(f1734q, "Search suggestions cursor threw exception.", e);
            View b = mo37240b(this.f1849h, this.f1848g, viewGroup);
            if (b != null) {
                ((C0273a) b.getTag()).f1751a.setText(e.toString());
            }
            return b;
        }
    }

    /* renamed from: a */
    private Drawable m37410a(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f1746v.getPackageName() + "/" + parseInt;
            Drawable b = m37404b(str2);
            if (b != null) {
                return b;
            }
            Drawable a = ContextCompat.m35941a(this.f1746v, parseInt);
            m37409a(str2, a);
            return a;
        } catch (Resources.NotFoundException unused) {
            Log.w(f1734q, "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable b2 = m37404b(str);
            if (b2 != null) {
                return b2;
            }
            Drawable b3 = m37406b(Uri.parse(str));
            m37409a(str, b3);
            return b3;
        }
    }

    /* renamed from: b */
    private Drawable m37406b(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return m37413a(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            } else {
                InputStream openInputStream = this.f1746v.getContentResolver().openInputStream(uri);
                if (openInputStream != null) {
                    Drawable createFromStream = Drawable.createFromStream(openInputStream, null);
                    try {
                        openInputStream.close();
                    } catch (IOException e) {
                        Log.e(f1734q, "Error closing icon stream for " + uri, e);
                    }
                    return createFromStream;
                }
                throw new FileNotFoundException("Failed to open " + uri);
            }
        } catch (FileNotFoundException e2) {
            Log.w(f1734q, "Icon not found: " + uri + ", " + e2.getMessage());
            return null;
        }
        Log.w(f1734q, "Icon not found: " + uri + ", " + e2.getMessage());
        return null;
    }

    /* renamed from: b */
    private Drawable m37404b(String str) {
        Drawable.ConstantState constantState = this.f1747w.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    /* renamed from: a */
    private void m37409a(String str, Drawable drawable) {
        if (drawable != null) {
            this.f1747w.put(str, drawable.getConstantState());
        }
    }

    /* renamed from: g */
    private Drawable m37400g(Cursor cursor) {
        Drawable a = m37416a(this.f1745u.getSearchActivity());
        return a != null ? a : this.f1849h.getPackageManager().getDefaultActivityIcon();
    }

    /* renamed from: a */
    private Drawable m37416a(ComponentName componentName) {
        String flattenToShortString = componentName.flattenToShortString();
        Drawable.ConstantState constantState = null;
        if (this.f1747w.containsKey(flattenToShortString)) {
            Drawable.ConstantState constantState2 = this.f1747w.get(flattenToShortString);
            if (constantState2 == null) {
                return null;
            }
            return constantState2.newDrawable(this.f1746v.getResources());
        }
        Drawable b = m37407b(componentName);
        if (b != null) {
            constantState = b.getConstantState();
        }
        this.f1747w.put(flattenToShortString, constantState);
        return b;
    }

    /* renamed from: b */
    private Drawable m37407b(ComponentName componentName) {
        PackageManager packageManager = this.f1849h.getPackageManager();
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
            Log.w(f1734q, "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            Log.w(f1734q, e.toString());
            return null;
        }
    }

    /* renamed from: a */
    public static String m37414a(Cursor cursor, String str) {
        return m37415a(cursor, cursor.getColumnIndex(str));
    }

    /* renamed from: a */
    private static String m37415a(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception e) {
            Log.e(f1734q, "unexpected error retrieving valid column from cursor, did the remote process die?", e);
            return null;
        }
    }

    /* renamed from: a */
    Drawable m37413a(Uri uri) throws FileNotFoundException {
        int parseInt;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            try {
                Resources resourcesForApplication = this.f1849h.getPackageManager().getResourcesForApplication(authority);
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
    Cursor m37417a(SearchableInfo searchableInfo, String str, int i) {
        String suggestAuthority;
        String[] strArr;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme(FirebaseAnalytics.C4012b.f22900N).authority(suggestAuthority).query("").fragment("");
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
        return this.f1849h.getContentResolver().query(fragment.build(), null, suggestSelection, strArr, null);
    }
}
