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
import androidx.core.content.C0464b;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;
import p006b.p007a.C0863a;
import p006b.p007a.C0868f;
import p006b.p040h.p041a.AbstractC1170c;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"RestrictedAPI"})
/* renamed from: androidx.appcompat.widget.a0 */
/* loaded from: classes.dex */
public class View$OnClickListenerC0219a0 extends AbstractC1170c implements View.OnClickListener {

    /* renamed from: l */
    private final SearchView f1063l;

    /* renamed from: m */
    private final SearchableInfo f1064m;

    /* renamed from: n */
    private final Context f1065n;

    /* renamed from: o */
    private final WeakHashMap<String, Drawable.ConstantState> f1066o;

    /* renamed from: p */
    private final int f1067p;

    /* renamed from: s */
    private ColorStateList f1070s;

    /* renamed from: q */
    private boolean f1068q = false;

    /* renamed from: r */
    private int f1069r = 1;

    /* renamed from: t */
    private int f1071t = -1;

    /* renamed from: u */
    private int f1072u = -1;

    /* renamed from: v */
    private int f1073v = -1;

    /* renamed from: w */
    private int f1074w = -1;

    /* renamed from: x */
    private int f1075x = -1;

    /* renamed from: y */
    private int f1076y = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.a0$a */
    /* loaded from: classes.dex */
    public static final class C0220a {

        /* renamed from: a */
        public final TextView f1077a;

        /* renamed from: b */
        public final TextView f1078b;

        /* renamed from: c */
        public final ImageView f1079c;

        /* renamed from: d */
        public final ImageView f1080d;

        /* renamed from: e */
        public final ImageView f1081e;

        public C0220a(View view) {
            this.f1077a = (TextView) view.findViewById(16908308);
            this.f1078b = (TextView) view.findViewById(16908309);
            this.f1079c = (ImageView) view.findViewById(16908295);
            this.f1080d = (ImageView) view.findViewById(16908296);
            this.f1081e = (ImageView) view.findViewById(C0868f.f4364s);
        }
    }

    public View$OnClickListenerC0219a0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f1063l = searchView;
        this.f1064m = searchableInfo;
        this.f1067p = searchView.getSuggestionCommitIconResId();
        this.f1065n = context;
        this.f1066o = weakHashMap;
    }

    /* renamed from: A */
    private void m25816A(String str, Drawable drawable) {
        if (drawable != null) {
            this.f1066o.put(str, drawable.getConstantState());
        }
    }

    /* renamed from: B */
    private void m25815B(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras == null || extras.getBoolean("in_progress")) {
        }
    }

    /* renamed from: k */
    private Drawable m25814k(String str) {
        Drawable.ConstantState constantState = this.f1066o.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    /* renamed from: l */
    private CharSequence m25813l(CharSequence charSequence) {
        if (this.f1070s == null) {
            TypedValue typedValue = new TypedValue();
            this.f5807d.getTheme().resolveAttribute(C0863a.f4228N, typedValue, true);
            this.f1070s = this.f5807d.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f1070s, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    /* renamed from: m */
    private Drawable m25812m(ComponentName componentName) {
        String nameNotFoundException;
        ActivityInfo activityInfo;
        int iconResource;
        PackageManager packageManager = this.f5807d.getPackageManager();
        try {
            activityInfo = packageManager.getActivityInfo(componentName, 128);
            iconResource = activityInfo.getIconResource();
        } catch (PackageManager.NameNotFoundException e) {
            nameNotFoundException = e.toString();
        }
        if (iconResource == 0) {
            return null;
        }
        Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
        if (drawable != null) {
            return drawable;
        }
        nameNotFoundException = "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString();
        Log.w("SuggestionsAdapter", nameNotFoundException);
        return null;
    }

    /* renamed from: n */
    private Drawable m25811n(ComponentName componentName) {
        String flattenToShortString = componentName.flattenToShortString();
        Drawable.ConstantState constantState = null;
        if (this.f1066o.containsKey(flattenToShortString)) {
            Drawable.ConstantState constantState2 = this.f1066o.get(flattenToShortString);
            if (constantState2 != null) {
                return constantState2.newDrawable(this.f1065n.getResources());
            }
            return null;
        }
        Drawable m25812m = m25812m(componentName);
        if (m25812m != null) {
            constantState = m25812m.getConstantState();
        }
        this.f1066o.put(flattenToShortString, constantState);
        return m25812m;
    }

    /* renamed from: o */
    public static String m25810o(Cursor cursor, String str) {
        return m25802w(cursor, cursor.getColumnIndex(str));
    }

    /* renamed from: p */
    private Drawable m25809p() {
        Drawable m25811n = m25811n(this.f1064m.getSearchActivity());
        return m25811n != null ? m25811n : this.f5807d.getPackageManager().getDefaultActivityIcon();
    }

    /* renamed from: q */
    private Drawable m25808q(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return m25807r(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream openInputStream = this.f1065n.getContentResolver().openInputStream(uri);
            if (openInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            Drawable createFromStream = Drawable.createFromStream(openInputStream, null);
            try {
                openInputStream.close();
            } catch (IOException e) {
                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e);
            }
            return createFromStream;
        } catch (FileNotFoundException e2) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e2.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e2.getMessage());
        return null;
    }

    /* renamed from: s */
    private Drawable m25806s(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f1065n.getPackageName() + "/" + parseInt;
            Drawable m25814k = m25814k(str2);
            if (m25814k != null) {
                return m25814k;
            }
            Drawable m24645d = C0464b.m24645d(this.f1065n, parseInt);
            m25816A(str2, m24645d);
            return m24645d;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable m25814k2 = m25814k(str);
            if (m25814k2 != null) {
                return m25814k2;
            }
            Drawable m25808q = m25808q(Uri.parse(str));
            m25816A(str, m25808q);
            return m25808q;
        }
    }

    /* renamed from: t */
    private Drawable m25805t(Cursor cursor) {
        int i = this.f1074w;
        if (i == -1) {
            return null;
        }
        Drawable m25806s = m25806s(cursor.getString(i));
        return m25806s != null ? m25806s : m25809p();
    }

    /* renamed from: u */
    private Drawable m25804u(Cursor cursor) {
        int i = this.f1075x;
        if (i == -1) {
            return null;
        }
        return m25806s(cursor.getString(i));
    }

    /* renamed from: w */
    private static String m25802w(Cursor cursor, int i) {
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

    /* renamed from: y */
    private void m25800y(ImageView imageView, Drawable drawable, int i) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    /* renamed from: z */
    private void m25799z(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        textView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @Override // p006b.p040h.p041a.AbstractC1165a, p006b.p040h.p041a.C1168b.AbstractC1169a
    /* renamed from: a */
    public void mo21456a(Cursor cursor) {
        if (this.f1068q) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor == null) {
                return;
            }
            cursor.close();
            return;
        }
        try {
            super.mo21456a(cursor);
            if (cursor == null) {
                return;
            }
            this.f1071t = cursor.getColumnIndex("suggest_text_1");
            this.f1072u = cursor.getColumnIndex("suggest_text_2");
            this.f1073v = cursor.getColumnIndex("suggest_text_2_url");
            this.f1074w = cursor.getColumnIndex("suggest_icon_1");
            this.f1075x = cursor.getColumnIndex("suggest_icon_2");
            this.f1076y = cursor.getColumnIndex("suggest_flags");
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e);
        }
    }

    @Override // p006b.p040h.p041a.AbstractC1165a, p006b.p040h.p041a.C1168b.AbstractC1169a
    /* renamed from: c */
    public CharSequence mo21454c(Cursor cursor) {
        String m25810o;
        String m25810o2;
        if (cursor == null) {
            return null;
        }
        String m25810o3 = m25810o(cursor, "suggest_intent_query");
        if (m25810o3 != null) {
            return m25810o3;
        }
        if (this.f1064m.shouldRewriteQueryFromData() && (m25810o2 = m25810o(cursor, "suggest_intent_data")) != null) {
            return m25810o2;
        }
        if (this.f1064m.shouldRewriteQueryFromText() && (m25810o = m25810o(cursor, "suggest_text_1")) != null) {
            return m25810o;
        }
        return null;
    }

    @Override // p006b.p040h.p041a.C1168b.AbstractC1169a
    /* renamed from: d */
    public Cursor mo21453d(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (this.f1063l.getVisibility() == 0 && this.f1063l.getWindowVisibility() == 0) {
            try {
                Cursor m25803v = m25803v(this.f1064m, charSequence2, 50);
                if (m25803v != null) {
                    m25803v.getCount();
                    return m25803v;
                }
            } catch (RuntimeException e) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e);
            }
        }
        return null;
    }

    @Override // p006b.p040h.p041a.AbstractC1165a
    /* renamed from: e */
    public void mo21460e(View view, Context context, Cursor cursor) {
        C0220a c0220a = (C0220a) view.getTag();
        int i = this.f1076y;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (c0220a.f1077a != null) {
            m25799z(c0220a.f1077a, m25802w(cursor, this.f1071t));
        }
        if (c0220a.f1078b != null) {
            String m25802w = m25802w(cursor, this.f1073v);
            CharSequence m25813l = m25802w != null ? m25813l(m25802w) : m25802w(cursor, this.f1072u);
            if (TextUtils.isEmpty(m25813l)) {
                TextView textView = c0220a.f1077a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    c0220a.f1077a.setMaxLines(2);
                }
            } else {
                TextView textView2 = c0220a.f1077a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    c0220a.f1077a.setMaxLines(1);
                }
            }
            m25799z(c0220a.f1078b, m25813l);
        }
        ImageView imageView = c0220a.f1079c;
        if (imageView != null) {
            m25800y(imageView, m25805t(cursor), 4);
        }
        ImageView imageView2 = c0220a.f1080d;
        if (imageView2 != null) {
            m25800y(imageView2, m25804u(cursor), 8);
        }
        int i3 = this.f1069r;
        if (i3 != 2 && (i3 != 1 || (i2 & 1) == 0)) {
            c0220a.f1081e.setVisibility(8);
            return;
        }
        c0220a.f1081e.setVisibility(0);
        c0220a.f1081e.setTag(c0220a.f1077a.getText());
        c0220a.f1081e.setOnClickListener(this);
    }

    @Override // p006b.p040h.p041a.AbstractC1165a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View mo21452g = mo21452g(this.f5807d, this.f5806c, viewGroup);
            if (mo21452g != null) {
                ((C0220a) mo21452g.getTag()).f1077a.setText(e.toString());
            }
            return mo21452g;
        }
    }

    @Override // p006b.p040h.p041a.AbstractC1165a, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View mo21451h = mo21451h(this.f5807d, this.f5806c, viewGroup);
            if (mo21451h != null) {
                ((C0220a) mo21451h.getTag()).f1077a.setText(e.toString());
            }
            return mo21451h;
        }
    }

    @Override // p006b.p040h.p041a.AbstractC1170c, p006b.p040h.p041a.AbstractC1165a
    /* renamed from: h */
    public View mo21451h(Context context, Cursor cursor, ViewGroup viewGroup) {
        View mo21451h = super.mo21451h(context, cursor, viewGroup);
        mo21451h.setTag(new C0220a(mo21451h));
        ((ImageView) mo21451h.findViewById(C0868f.f4364s)).setImageResource(this.f1067p);
        return mo21451h;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        m25815B(mo21455b());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        m25815B(mo21455b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f1063l.m25924U((CharSequence) tag);
        }
    }

    /* renamed from: r */
    Drawable m25807r(Uri uri) {
        int parseInt;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f5807d.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    parseInt = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else if (size != 2) {
                throw new FileNotFoundException("More than two path segments: " + uri);
            } else {
                parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (parseInt != 0) {
                return resourcesForApplication.getDrawable(parseInt);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    /* renamed from: v */
    Cursor m25803v(SearchableInfo searchableInfo, String str, int i) {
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
        return this.f5807d.getContentResolver().query(fragment.build(), null, suggestSelection, strArr2, null);
    }

    /* renamed from: x */
    public void m25801x(int i) {
        this.f1069r = i;
    }
}
