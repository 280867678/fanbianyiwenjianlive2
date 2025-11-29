package tencent.p488p;

import android.app.SearchableInfo;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import com.qq.ssw6.R;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.WeakHashMap;
import tencent.p582s0.ResourceCursorAdapter;
import tencent.p583s1.outline;

/* renamed from: tencent.p.e0 */
/* loaded from: classes.dex */
public class SuggestionsAdapter extends ResourceCursorAdapter implements View.OnClickListener {

    /* renamed from: y */
    public static final /* synthetic */ int f16677y = 0;

    /* renamed from: l */
    public final SearchView f16678l;

    /* renamed from: m */
    public final SearchableInfo f16679m;

    /* renamed from: n */
    public final Context f16680n;

    /* renamed from: o */
    public final WeakHashMap<String, Drawable.ConstantState> f16681o;

    /* renamed from: p */
    public final int f16682p;

    /* renamed from: r */
    public ColorStateList f16684r;

    /* renamed from: q */
    public int f16683q = 1;

    /* renamed from: s */
    public int f16685s = -1;

    /* renamed from: t */
    public int f16686t = -1;

    /* renamed from: u */
    public int f16687u = -1;

    /* renamed from: v */
    public int f16688v = -1;

    /* renamed from: w */
    public int f16689w = -1;

    /* renamed from: x */
    public int f16690x = -1;

    /* compiled from: SuggestionsAdapter.java */
    /* renamed from: tencent.p.e0$a */
    /* loaded from: classes.dex */
    public static final class C4237a {

        /* renamed from: a */
        public final TextView f16691a;

        /* renamed from: b */
        public final TextView f16692b;

        /* renamed from: c */
        public final ImageView f16693c;

        /* renamed from: d */
        public final ImageView f16694d;

        /* renamed from: e */
        public final ImageView f16695e;

        public C4237a(View view) {
            this.f16691a = (TextView) view.findViewById(16908308);
            this.f16692b = (TextView) view.findViewById(16908309);
            this.f16693c = (ImageView) view.findViewById(16908295);
            this.f16694d = (ImageView) view.findViewById(16908296);
            this.f16695e = (ImageView) view.findViewById(R.id.edit_query);
        }
    }

    public SuggestionsAdapter(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f16678l = searchView;
        this.f16679m = searchableInfo;
        this.f16682p = searchView.getSuggestionCommitIconResId();
        this.f16680n = context;
        this.f16681o = weakHashMap;
    }

    /* renamed from: h */
    public static String m5201h(Cursor cursor, int i) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0146  */
    @Override // tencent.p582s0.CursorAdapter
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo3669a(android.view.View r18, android.content.Context r19, android.database.Cursor r20) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p488p.SuggestionsAdapter.mo3669a(android.view.View, android.content.Context, android.database.Cursor):void");
    }

    @Override // tencent.p582s0.CursorAdapter
    /* renamed from: b */
    public void mo3668b(Cursor cursor) {
        try {
            super.mo3668b(cursor);
            if (cursor != null) {
                this.f16685s = cursor.getColumnIndex("suggest_text_1");
                this.f16686t = cursor.getColumnIndex("suggest_text_2");
                this.f16687u = cursor.getColumnIndex("suggest_text_2_url");
                this.f16688v = cursor.getColumnIndex("suggest_icon_1");
                this.f16689w = cursor.getColumnIndex("suggest_icon_2");
                this.f16690x = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e);
        }
    }

    @Override // tencent.p582s0.CursorAdapter
    /* renamed from: c */
    public CharSequence mo3667c(Cursor cursor) {
        String h;
        String h2;
        if (cursor == null) {
            return null;
        }
        String h3 = m5201h(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (h3 != null) {
            return h3;
        }
        if (this.f16679m.shouldRewriteQueryFromData() && (h2 = m5201h(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return h2;
        }
        if (!this.f16679m.shouldRewriteQueryFromText() || (h = m5201h(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return h;
    }

    @Override // tencent.p582s0.ResourceCursorAdapter, tencent.p582s0.CursorAdapter
    /* renamed from: d */
    public View mo3666d(Context context, Cursor cursor, ViewGroup viewGroup) {
        View inflate = this.f20104k.inflate(this.f20102i, viewGroup, false);
        inflate.setTag(new C4237a(inflate));
        ((ImageView) inflate.findViewById(R.id.edit_query)).setImageResource(this.f16682p);
        return inflate;
    }

    /* renamed from: e */
    public Drawable m5204e(Uri uri) {
        int parseInt;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            try {
                Resources resourcesForApplication = this.f16680n.getPackageManager().getResourcesForApplication(authority);
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments != null) {
                    int size = pathSegments.size();
                    if (size == 1) {
                        try {
                            parseInt = Integer.parseInt(pathSegments.get(0));
                        } catch (NumberFormatException unused) {
                            throw new FileNotFoundException(outline.m3664B("Single path segment is not a resource ID: ", uri));
                        }
                    } else if (size == 2) {
                        parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
                    } else {
                        throw new FileNotFoundException(outline.m3664B("More than two path segments: ", uri));
                    }
                    if (parseInt != 0) {
                        return resourcesForApplication.getDrawable(parseInt);
                    }
                    throw new FileNotFoundException(outline.m3664B("No resource found for: ", uri));
                }
                throw new FileNotFoundException(outline.m3664B("No path: ", uri));
            } catch (PackageManager.NameNotFoundException unused2) {
                throw new FileNotFoundException(outline.m3664B("No package found for authority: ", uri));
            }
        } else {
            throw new FileNotFoundException(outline.m3664B("No authority: ", uri));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0133  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.drawable.Drawable m5203f(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p488p.SuggestionsAdapter.m5203f(java.lang.String):android.graphics.drawable.Drawable");
    }

    /* renamed from: g */
    public Cursor m5202g(SearchableInfo searchableInfo, String str, int i) {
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
        return this.f16680n.getContentResolver().query(fragment.build(), null, suggestSelection, strArr2, null);
    }

    @Override // tencent.p582s0.CursorAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View inflate = this.f20104k.inflate(this.f20103j, viewGroup, false);
            if (inflate != null) {
                ((C4237a) inflate.getTag()).f16691a.setText(e.toString());
            }
            return inflate;
        }
    }

    @Override // tencent.p582s0.CursorAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View d = mo3666d(this.f16680n, this.f20095c, viewGroup);
            ((C4237a) d.getTag()).f16691a.setText(e.toString());
            return d;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    /* renamed from: i */
    public final void m5200i(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras == null || extras.getBoolean("in_progress")) {
        }
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        m5200i(this.f20095c);
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        m5200i(this.f20095c);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f16678l.m12474x((CharSequence) tag);
        }
    }
}
