package android.support.p036v7.widget;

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
import android.support.p025v4.content.ContextCompat;
import android.support.p025v4.widget.ResourceCursorAdapter;
import android.support.p036v7.p037a.C0512a;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* renamed from: android.support.v7.widget.bk */
/* loaded from: classes.dex */
class SuggestionsAdapter extends ResourceCursorAdapter implements View.OnClickListener {

    /* renamed from: k */
    private final SearchView f4093k;

    /* renamed from: l */
    private final SearchableInfo f4094l;

    /* renamed from: m */
    private final Context f4095m;

    /* renamed from: n */
    private final WeakHashMap<String, Drawable.ConstantState> f4096n;

    /* renamed from: o */
    private final int f4097o;

    /* renamed from: r */
    private ColorStateList f4100r;

    /* renamed from: p */
    private boolean f4098p = false;

    /* renamed from: q */
    private int f4099q = 1;

    /* renamed from: s */
    private int f4101s = -1;

    /* renamed from: t */
    private int f4102t = -1;

    /* renamed from: u */
    private int f4103u = -1;

    /* renamed from: v */
    private int f4104v = -1;

    /* renamed from: w */
    private int f4105w = -1;

    /* renamed from: x */
    private int f4106x = -1;

    /* renamed from: j */
    private final SearchManager f4092j = (SearchManager) this.f2540d.getSystemService("search");

    @Override // android.support.p025v4.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    public SuggestionsAdapter(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f4093k = searchView;
        this.f4094l = searchableInfo;
        this.f4097o = searchView.getSuggestionCommitIconResId();
        this.f4095m = context;
        this.f4096n = weakHashMap;
    }

    /* renamed from: a */
    public void m22046a(int i) {
        this.f4099q = i;
    }

    @Override // android.support.p025v4.widget.CursorAdapter, android.support.p025v4.widget.CursorFilter.AbstractC0500a
    /* renamed from: a */
    public Cursor mo22035a(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (this.f4093k.getVisibility() != 0 || this.f4093k.getWindowVisibility() != 0) {
            return null;
        }
        try {
            Cursor a = m22045a(this.f4094l, charSequence2, 50);
            if (a != null) {
                a.getCount();
                return a;
            }
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e);
        }
        return null;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        m22027d(mo23538a());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        m22027d(mo23538a());
    }

    /* renamed from: d */
    private void m22027d(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null && !extras.getBoolean("in_progress")) {
        }
    }

    @Override // android.support.p025v4.widget.CursorAdapter, android.support.p025v4.widget.CursorFilter.AbstractC0500a
    /* renamed from: a */
    public void mo22042a(Cursor cursor) {
        if (this.f4098p) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.mo22042a(cursor);
            if (cursor != null) {
                this.f4101s = cursor.getColumnIndex("suggest_text_1");
                this.f4102t = cursor.getColumnIndex("suggest_text_2");
                this.f4103u = cursor.getColumnIndex("suggest_text_2_url");
                this.f4104v = cursor.getColumnIndex("suggest_icon_1");
                this.f4105w = cursor.getColumnIndex("suggest_icon_2");
                this.f4106x = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e);
        }
    }

    @Override // android.support.p025v4.widget.ResourceCursorAdapter, android.support.p025v4.widget.CursorAdapter
    /* renamed from: a */
    public View mo22043a(Context context, Cursor cursor, ViewGroup viewGroup) {
        View a = super.mo22043a(context, cursor, viewGroup);
        a.setTag(new C0767a(a));
        ((ImageView) a.findViewById(C0512a.C0518f.edit_query)).setImageResource(this.f4097o);
        return a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SuggestionsAdapter.java */
    /* renamed from: android.support.v7.widget.bk$a */
    /* loaded from: classes.dex */
    public static final class C0767a {

        /* renamed from: a */
        public final TextView f4107a;

        /* renamed from: b */
        public final TextView f4108b;

        /* renamed from: c */
        public final ImageView f4109c;

        /* renamed from: d */
        public final ImageView f4110d;

        /* renamed from: e */
        public final ImageView f4111e;

        public C0767a(View view) {
            this.f4107a = (TextView) view.findViewById(16908308);
            this.f4108b = (TextView) view.findViewById(16908309);
            this.f4109c = (ImageView) view.findViewById(16908295);
            this.f4110d = (ImageView) view.findViewById(16908296);
            this.f4111e = (ImageView) view.findViewById(C0512a.C0518f.edit_query);
        }
    }

    @Override // android.support.p025v4.widget.CursorAdapter
    /* renamed from: a */
    public void mo22038a(View view, Context context, Cursor cursor) {
        CharSequence charSequence;
        C0767a aVar = (C0767a) view.getTag();
        int i = this.f4106x;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (aVar.f4107a != null) {
            m22036a(aVar.f4107a, m22041a(cursor, this.f4101s));
        }
        if (aVar.f4108b != null) {
            String a = m22041a(cursor, this.f4103u);
            if (a != null) {
                charSequence = m22030b((CharSequence) a);
            } else {
                charSequence = m22041a(cursor, this.f4102t);
            }
            if (TextUtils.isEmpty(charSequence)) {
                if (aVar.f4107a != null) {
                    aVar.f4107a.setSingleLine(false);
                    aVar.f4107a.setMaxLines(2);
                }
            } else if (aVar.f4107a != null) {
                aVar.f4107a.setSingleLine(true);
                aVar.f4107a.setMaxLines(1);
            }
            m22036a(aVar.f4108b, charSequence);
        }
        if (aVar.f4109c != null) {
            m22037a(aVar.f4109c, m22026e(cursor), 4);
        }
        if (aVar.f4110d != null) {
            m22037a(aVar.f4110d, m22025f(cursor), 8);
        }
        int i3 = this.f4099q;
        if (i3 == 2 || (i3 == 1 && (i2 & 1) != 0)) {
            aVar.f4111e.setVisibility(0);
            aVar.f4111e.setTag(aVar.f4107a.getText());
            aVar.f4111e.setOnClickListener(this);
            return;
        }
        aVar.f4111e.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f4093k.m22628a((CharSequence) tag);
        }
    }

    /* renamed from: b */
    private CharSequence m22030b(CharSequence charSequence) {
        if (this.f4100r == null) {
            TypedValue typedValue = new TypedValue();
            this.f2540d.getTheme().resolveAttribute(C0512a.C0513a.textColorSearchUrl, typedValue, true);
            this.f4100r = this.f2540d.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f4100r, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    /* renamed from: a */
    private void m22036a(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    /* renamed from: e */
    private Drawable m22026e(Cursor cursor) {
        int i = this.f4104v;
        if (i == -1) {
            return null;
        }
        Drawable a = m22034a(cursor.getString(i));
        return a != null ? a : m22024g(cursor);
    }

    /* renamed from: f */
    private Drawable m22025f(Cursor cursor) {
        int i = this.f4105w;
        if (i == -1) {
            return null;
        }
        return m22034a(cursor.getString(i));
    }

    /* renamed from: a */
    private void m22037a(ImageView imageView, Drawable drawable, int i) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    @Override // android.support.p025v4.widget.CursorAdapter, android.support.p025v4.widget.CursorFilter.AbstractC0500a
    /* renamed from: c */
    public CharSequence mo22028c(Cursor cursor) {
        String a;
        String a2;
        if (cursor == null) {
            return null;
        }
        String a3 = m22040a(cursor, "suggest_intent_query");
        if (a3 != null) {
            return a3;
        }
        if (this.f4094l.shouldRewriteQueryFromData() && (a2 = m22040a(cursor, "suggest_intent_data")) != null) {
            return a2;
        }
        if (!this.f4094l.shouldRewriteQueryFromText() || (a = m22040a(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return a;
    }

    @Override // android.support.p025v4.widget.CursorAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View a = mo22043a(this.f2540d, this.f2539c, viewGroup);
            if (a != null) {
                ((C0767a) a.getTag()).f4107a.setText(e.toString());
            }
            return a;
        }
    }

    @Override // android.support.p025v4.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View b = mo23469b(this.f2540d, this.f2539c, viewGroup);
            if (b != null) {
                ((C0767a) b.getTag()).f4107a.setText(e.toString());
            }
            return b;
        }
    }

    /* renamed from: a */
    private Drawable m22034a(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f4095m.getPackageName() + "/" + parseInt;
            Drawable b = m22029b(str2);
            if (b != null) {
                return b;
            }
            Drawable a = ContextCompat.m24404a(this.f4095m, parseInt);
            m22033a(str2, a);
            return a;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable b2 = m22029b(str);
            if (b2 != null) {
                return b2;
            }
            Drawable b3 = m22031b(Uri.parse(str));
            m22033a(str, b3);
            return b3;
        }
    }

    /* renamed from: b */
    private Drawable m22031b(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return m22039a(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            } else {
                InputStream openInputStream = this.f4095m.getContentResolver().openInputStream(uri);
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

    /* renamed from: b */
    private Drawable m22029b(String str) {
        Drawable.ConstantState constantState = this.f4096n.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    /* renamed from: a */
    private void m22033a(String str, Drawable drawable) {
        if (drawable != null) {
            this.f4096n.put(str, drawable.getConstantState());
        }
    }

    /* renamed from: g */
    private Drawable m22024g(Cursor cursor) {
        Drawable a = m22044a(this.f4094l.getSearchActivity());
        return a != null ? a : this.f2540d.getPackageManager().getDefaultActivityIcon();
    }

    /* renamed from: a */
    private Drawable m22044a(ComponentName componentName) {
        String flattenToShortString = componentName.flattenToShortString();
        Drawable.ConstantState constantState = null;
        if (this.f4096n.containsKey(flattenToShortString)) {
            Drawable.ConstantState constantState2 = this.f4096n.get(flattenToShortString);
            if (constantState2 == null) {
                return null;
            }
            return constantState2.newDrawable(this.f4095m.getResources());
        }
        Drawable b = m22032b(componentName);
        if (b != null) {
            constantState = b.getConstantState();
        }
        this.f4096n.put(flattenToShortString, constantState);
        return b;
    }

    /* renamed from: b */
    private Drawable m22032b(ComponentName componentName) {
        PackageManager packageManager = this.f2540d.getPackageManager();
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
    public static String m22040a(Cursor cursor, String str) {
        return m22041a(cursor, cursor.getColumnIndex(str));
    }

    /* renamed from: a */
    private static String m22041a(Cursor cursor, int i) {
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
    Drawable m22039a(Uri uri) throws FileNotFoundException {
        int parseInt;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            try {
                Resources resourcesForApplication = this.f2540d.getPackageManager().getResourcesForApplication(authority);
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
    Cursor m22045a(SearchableInfo searchableInfo, String str, int i) {
        String suggestAuthority;
        String[] strArr;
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
            strArr = null;
        }
        if (i > 0) {
            fragment.appendQueryParameter(TUIKitConstants.Selection.LIMIT, String.valueOf(i));
        }
        return this.f2540d.getContentResolver().query(fragment.build(), null, suggestSelection, strArr, null);
    }
}
