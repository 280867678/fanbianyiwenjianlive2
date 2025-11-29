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
import androidx.appcompat.R;
import b.d.b.c;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: SuggestionsAdapter.java */
@SuppressLint({"RestrictedAPI"})
/* loaded from: classes.dex */
class z extends c implements View.OnClickListener {
    private static final boolean Q0 = false;
    private static final String R0 = "SuggestionsAdapter";
    private static final int S0 = 50;
    static final int T0 = 0;
    static final int U0 = 1;
    static final int V0 = 2;
    static final int W0 = -1;
    private final SearchView C0;
    private final SearchableInfo D0;
    private final Context E0;
    private final WeakHashMap<String, Drawable.ConstantState> F0;
    private final int G0;
    private ColorStateList J0;
    private boolean H0 = false;
    private int I0 = 1;
    private int K0 = -1;
    private int L0 = -1;
    private int M0 = -1;
    private int N0 = -1;
    private int O0 = -1;
    private int P0 = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SuggestionsAdapter.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final TextView f306a;

        /* renamed from: b  reason: collision with root package name */
        public final TextView f307b;

        /* renamed from: c  reason: collision with root package name */
        public final ImageView f308c;

        /* renamed from: d  reason: collision with root package name */
        public final ImageView f309d;
        public final ImageView e;

        public a(View view) {
            this.f306a = (TextView) view.findViewById(16908308);
            this.f307b = (TextView) view.findViewById(16908309);
            this.f308c = (ImageView) view.findViewById(16908295);
            this.f309d = (ImageView) view.findViewById(16908296);
            this.e = (ImageView) view.findViewById(R.id.edit_query);
        }
    }

    public z(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), (Cursor) null, true);
        this.C0 = searchView;
        this.D0 = searchableInfo;
        this.G0 = searchView.getSuggestionCommitIconResId();
        this.E0 = context;
        this.F0 = weakHashMap;
    }

    private void f(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras == null || extras.getBoolean("in_progress")) {
        }
    }

    @Override // b.d.b.a, b.d.b.b.a
    public Cursor a(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (this.C0.getVisibility() == 0 && this.C0.getWindowVisibility() == 0) {
            try {
                Cursor a2 = a(this.D0, charSequence2, 50);
                if (a2 != null) {
                    a2.getCount();
                    return a2;
                }
            } catch (RuntimeException e) {
                Log.w(R0, "Search suggestions query threw an exception.", e);
            }
        }
        return null;
    }

    @Override // b.d.b.a, b.d.b.b.a
    public void b(Cursor cursor) {
        if (this.H0) {
            Log.w(R0, "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.b(cursor);
            if (cursor != null) {
                this.K0 = cursor.getColumnIndex("suggest_text_1");
                this.L0 = cursor.getColumnIndex("suggest_text_2");
                this.M0 = cursor.getColumnIndex("suggest_text_2_url");
                this.N0 = cursor.getColumnIndex("suggest_icon_1");
                this.O0 = cursor.getColumnIndex("suggest_icon_2");
                this.P0 = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            Log.e(R0, "error changing cursor and caching columns", e);
        }
    }

    public void c(int i) {
        this.I0 = i;
    }

    public void d() {
        b((Cursor) null);
        this.H0 = true;
    }

    public int e() {
        return this.I0;
    }

    @Override // b.d.b.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w(R0, "Search suggestions cursor threw exception.", e);
            View a2 = a(this.r0, this.q0, viewGroup);
            if (a2 != null) {
                ((a) a2.getTag()).f306a.setText(e.toString());
            }
            return a2;
        }
    }

    @Override // b.d.b.a, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w(R0, "Search suggestions cursor threw exception.", e);
            View b2 = b(this.r0, this.q0, viewGroup);
            if (b2 != null) {
                ((a) b2.getTag()).f306a.setText(e.toString());
            }
            return b2;
        }
    }

    @Override // b.d.b.a, android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        f(a());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        f(a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.C0.a((CharSequence) tag);
        }
    }

    private Drawable e(Cursor cursor) {
        int i = this.O0;
        if (i == -1) {
            return null;
        }
        return b(cursor.getString(i));
    }

    private Drawable d(Cursor cursor) {
        int i = this.N0;
        if (i == -1) {
            return null;
        }
        Drawable b2 = b(cursor.getString(i));
        return b2 != null ? b2 : f();
    }

    private Drawable f() {
        Drawable b2 = b(this.D0.getSearchActivity());
        return b2 != null ? b2 : this.r0.getPackageManager().getDefaultActivityIcon();
    }

    @Override // b.d.b.a
    public void a(View view, Context context, Cursor cursor) {
        CharSequence charSequence;
        a aVar = (a) view.getTag();
        int i = this.P0;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (aVar.f306a != null) {
            a(aVar.f306a, a(cursor, this.K0));
        }
        if (aVar.f307b != null) {
            String a2 = a(cursor, this.M0);
            if (a2 != null) {
                charSequence = b((CharSequence) a2);
            } else {
                charSequence = a(cursor, this.L0);
            }
            if (TextUtils.isEmpty(charSequence)) {
                TextView textView = aVar.f306a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f306a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f306a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f306a.setMaxLines(1);
                }
            }
            a(aVar.f307b, charSequence);
        }
        ImageView imageView = aVar.f308c;
        if (imageView != null) {
            a(imageView, d(cursor), 4);
        }
        ImageView imageView2 = aVar.f309d;
        if (imageView2 != null) {
            a(imageView2, e(cursor), 8);
        }
        int i3 = this.I0;
        if (i3 == 2 || (i3 == 1 && (i2 & 1) != 0)) {
            aVar.e.setVisibility(0);
            aVar.e.setTag(aVar.f306a.getText());
            aVar.e.setOnClickListener(this);
            return;
        }
        aVar.e.setVisibility(8);
    }

    @Override // b.d.b.c, b.d.b.a
    public View b(Context context, Cursor cursor, ViewGroup viewGroup) {
        View b2 = super.b(context, cursor, viewGroup);
        b2.setTag(new a(b2));
        ((ImageView) b2.findViewById(R.id.edit_query)).setImageResource(this.G0);
        return b2;
    }

    private CharSequence b(CharSequence charSequence) {
        if (this.J0 == null) {
            TypedValue typedValue = new TypedValue();
            this.r0.getTheme().resolveAttribute(R.attr.textColorSearchUrl, typedValue, true);
            this.J0 = this.r0.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.J0, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private Drawable b(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(str);
            String str2 = "android.resource://" + this.E0.getPackageName() + "/" + parseInt;
            Drawable a2 = a(str2);
            if (a2 != null) {
                return a2;
            }
            Drawable c2 = androidx.core.content.c.c(this.E0, parseInt);
            a(str2, c2);
            return c2;
        } catch (Resources.NotFoundException unused) {
            Log.w(R0, "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable a3 = a(str);
            if (a3 != null) {
                return a3;
            }
            Drawable b2 = b(Uri.parse(str));
            a(str, b2);
            return b2;
        }
    }

    private void a(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    private Drawable b(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return a(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            } else {
                InputStream openInputStream = this.E0.getContentResolver().openInputStream(uri);
                if (openInputStream != null) {
                    Drawable createFromStream = Drawable.createFromStream(openInputStream, null);
                    try {
                        openInputStream.close();
                    } catch (IOException e) {
                        Log.e(R0, "Error closing icon stream for " + uri, e);
                    }
                    return createFromStream;
                }
                throw new FileNotFoundException("Failed to open " + uri);
            }
        } catch (FileNotFoundException e2) {
            Log.w(R0, "Icon not found: " + uri + ", " + e2.getMessage());
            return null;
        }
        Log.w(R0, "Icon not found: " + uri + ", " + e2.getMessage());
        return null;
    }

    private void a(ImageView imageView, Drawable drawable, int i) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    @Override // b.d.b.a, b.d.b.b.a
    public CharSequence a(Cursor cursor) {
        String a2;
        String a3;
        if (cursor == null) {
            return null;
        }
        String a4 = a(cursor, "suggest_intent_query");
        if (a4 != null) {
            return a4;
        }
        if (this.D0.shouldRewriteQueryFromData() && (a3 = a(cursor, "suggest_intent_data")) != null) {
            return a3;
        }
        if (!this.D0.shouldRewriteQueryFromText() || (a2 = a(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return a2;
    }

    private Drawable a(String str) {
        Drawable.ConstantState constantState = this.F0.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private Drawable b(ComponentName componentName) {
        String flattenToShortString = componentName.flattenToShortString();
        Drawable.ConstantState constantState = null;
        if (this.F0.containsKey(flattenToShortString)) {
            Drawable.ConstantState constantState2 = this.F0.get(flattenToShortString);
            if (constantState2 == null) {
                return null;
            }
            return constantState2.newDrawable(this.E0.getResources());
        }
        Drawable a2 = a(componentName);
        if (a2 != null) {
            constantState = a2.getConstantState();
        }
        this.F0.put(flattenToShortString, constantState);
        return a2;
    }

    private void a(String str, Drawable drawable) {
        if (drawable != null) {
            this.F0.put(str, drawable.getConstantState());
        }
    }

    private Drawable a(ComponentName componentName) {
        PackageManager packageManager = this.r0.getPackageManager();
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
            Log.w(R0, "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            Log.w(R0, e.toString());
            return null;
        }
    }

    public static String a(Cursor cursor, String str) {
        return a(cursor, cursor.getColumnIndex(str));
    }

    private static String a(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception e) {
            Log.e(R0, "unexpected error retrieving valid column from cursor, did the remote process die?", e);
            return null;
        }
    }

    Drawable a(Uri uri) throws FileNotFoundException {
        int parseInt;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            try {
                Resources resourcesForApplication = this.r0.getPackageManager().getResourcesForApplication(authority);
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

    Cursor a(SearchableInfo searchableInfo, String str, int i) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme(FirebaseAnalytics.b.N).authority(suggestAuthority).query("").fragment("");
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
        if (i > 0) {
            fragment.appendQueryParameter("limit", String.valueOf(i));
        }
        return this.r0.getContentResolver().query(fragment.build(), null, suggestSelection, strArr, null);
    }
}
