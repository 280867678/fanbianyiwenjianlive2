package cd;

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
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.widget.ResourceCursorAdapter;
import android.support.p022v7.widget.SearchView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̙̗̙̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class View$OnClickListenerC22623 extends ResourceCursorAdapter implements View.OnClickListener {
    private static final boolean DBG = false;
    private static final String LOG_TAG = "SuggestionsAdapter";

    /* renamed from: ̖̖̖̖̙̙̗  reason: not valid java name and contains not printable characters */
    static final int f68498 = 1;

    /* renamed from: ̖̙̙̙̙̙̙  reason: not valid java name and contains not printable characters */
    static final int f68499 = 2;

    /* renamed from: ̗̖̗̙̗̙̗  reason: not valid java name and contains not printable characters */
    static final int f68500 = -1;

    /* renamed from: ̙̖̖̖̖̙̙  reason: not valid java name and contains not printable characters */
    static final int f68501 = 0;

    /* renamed from: ̙̖̖̙̖̙̙  reason: not valid java name and contains not printable characters */
    private static final int f68502 = 50;

    /* renamed from: ̖̖̖̖̙̙̙  reason: not valid java name and contains not printable characters */
    private final SearchView f68504;

    /* renamed from: ̖̖̙̙̖̖̗  reason: not valid java name and contains not printable characters */
    private final int f68506;

    /* renamed from: ̖̖̙̙̙̖̙  reason: not valid java name and contains not printable characters */
    private final WeakHashMap<String, Drawable.ConstantState> f68507;

    /* renamed from: ̖̙̙̖̙̖̙  reason: not valid java name and contains not printable characters */
    private final Context f68510;

    /* renamed from: ̗̗̗̗̗̗̙  reason: not valid java name and contains not printable characters */
    private final SearchableInfo f68512;

    /* renamed from: ̙̙̙̖̙̙̙  reason: not valid java name and contains not printable characters */
    private ColorStateList f68514;
    private boolean mClosed = false;

    /* renamed from: ̖̙̖̙̖̙̗  reason: not valid java name and contains not printable characters */
    private int f68509 = 1;

    /* renamed from: ̙̙̙̙̖̙̗  reason: not valid java name and contains not printable characters */
    private int f68515 = -1;

    /* renamed from: ̖̙̖̖̖̙̙  reason: not valid java name and contains not printable characters */
    private int f68508 = -1;

    /* renamed from: ̖̙̙̙̖̙̙  reason: not valid java name and contains not printable characters */
    private int f68511 = -1;

    /* renamed from: ̖̖̖̙̙̖̗  reason: not valid java name and contains not printable characters */
    private int f68505 = -1;

    /* renamed from: ̖̖̖̖̙̖̗  reason: not valid java name and contains not printable characters */
    private int f68503 = -1;

    /* renamed from: ̙̖̖̖̙̖̙  reason: not valid java name and contains not printable characters */
    private int f68513 = -1;

    /* renamed from: ̙̙̙̙̖̙̙  reason: not valid java name and contains not printable characters */
    private final SearchManager f68516 = (SearchManager) this.mContext.getSystemService(CryptoBox.decrypt("EFCC4DE4A19BCCB8"));

    @Override // android.support.p019v4.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    public View$OnClickListenerC22623(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), (Cursor) null, true);
        this.f68504 = searchView;
        this.f68512 = searchableInfo;
        this.f68506 = searchView.getSuggestionCommitIconResId();
        this.f68510 = context;
        this.f68507 = weakHashMap;
    }

    /* renamed from: ̗̙̙̙̙  reason: not valid java name and contains not printable characters */
    public void m72972(int i) {
        this.f68509 = i;
    }

    /* renamed from: ̗̙̗̙̗̗  reason: not valid java name and contains not printable characters */
    public int m72971() {
        return this.f68509;
    }

    @Override // android.support.p019v4.widget.CursorAdapter, android.support.p019v4.widget.CursorFilter.CursorFilterClient
    public Cursor runQueryOnBackgroundThread(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (this.f68504.getVisibility() != 0 || this.f68504.getWindowVisibility() != 0) {
            return null;
        }
        try {
            Cursor cursor = m69289(this.f68512, charSequence2, 50);
            if (cursor != null) {
                cursor.getCount();
                return cursor;
            }
        } catch (RuntimeException e) {
            Log.w(CryptoBox.decrypt("BBE315E1B3B605AC1F91D9F6678A03A023315AC75306C610"), CryptoBox.decrypt("F6C7C94B7E9A0DF37A95D5ABB8A103CA24838CD9182C7F21E94AE7F15CAF831C7F202A285D086241E4D36A77A3A35F1C"), e);
        }
        return null;
    }

    public void close() {
        changeCursor(null);
        this.mClosed = true;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        m69287(getCursor());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        m69287(getCursor());
    }

    /* renamed from: ̗ */
    private void m69287(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null && !extras.getBoolean(CryptoBox.decrypt("0ACB2802A0902DCBC5C2567EBAB7B327"))) {
        }
    }

    @Override // android.support.p019v4.widget.CursorAdapter, android.support.p019v4.widget.CursorFilter.CursorFilterClient
    public void changeCursor(Cursor cursor) {
        if (this.mClosed) {
            Log.w(CryptoBox.decrypt("BBE315E1B3B605AC1F91D9F6678A03A023315AC75306C610"), CryptoBox.decrypt("AA2C96B4E72D8A3A0F71E823CE644A4DF6E12D34E50E99E53446F4C8DD800B46EEF9DBB547F0EBF86216211E58060C95C8EA135857A98A20"));
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.changeCursor(cursor);
            if (cursor != null) {
                this.f68515 = cursor.getColumnIndex(CryptoBox.decrypt("E908104FE98EE7B1A0CF320AB0CB829C"));
                this.f68508 = cursor.getColumnIndex(CryptoBox.decrypt("E908104FE98EE7B1FE8D04E27465A203"));
                this.f68511 = cursor.getColumnIndex(CryptoBox.decrypt("E908104FE98EE7B1A4E64A4BA3EF52F6B4FBE1B68BF6D285"));
                this.f68505 = cursor.getColumnIndex(CryptoBox.decrypt("E908104FE98EE7B147C0E07C3C05FF49"));
                this.f68503 = cursor.getColumnIndex(CryptoBox.decrypt("E908104FE98EE7B1FB48136AA337DAA2"));
                this.f68513 = cursor.getColumnIndex(CryptoBox.decrypt("E908104FE98EE7B108DE517D420EEB80"));
            }
        } catch (Exception e) {
            Log.e(CryptoBox.decrypt("BBE315E1B3B605AC1F91D9F6678A03A023315AC75306C610"), CryptoBox.decrypt("4551C49E9D9B728DB36D1AA2E82CD94B9EDEB2BAB5D29C64277E7CDAF3777C5D0DF6F101D7BAF4079ED431EE460D11B3"), e);
        }
    }

    @Override // android.support.p019v4.widget.ResourceCursorAdapter, android.support.p019v4.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        View newView = super.newView(context, cursor, viewGroup);
        newView.setTag(new C22622(newView));
        ((ImageView) newView.findViewById(C22828.edit_query)).setImageResource(this.f68506);
        return newView;
    }

    @Override // android.support.p019v4.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        CharSequence charSequence;
        C22622 r7 = (C22622) view.getTag();
        int i = this.f68513;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (r7.f68495 != null) {
            m69282(r7.f68495, m69286(cursor, this.f68515));
        }
        if (r7.f68494 != null) {
            String str = m69286(cursor, this.f68511);
            if (str != null) {
                charSequence = m72969((CharSequence) str);
            } else {
                charSequence = m69286(cursor, this.f68508);
            }
            if (TextUtils.isEmpty(charSequence)) {
                if (r7.f68495 != null) {
                    r7.f68495.setSingleLine(false);
                    r7.f68495.setMaxLines(2);
                }
            } else if (r7.f68495 != null) {
                r7.f68495.setSingleLine(true);
                r7.f68495.setMaxLines(1);
            }
            m69282(r7.f68494, charSequence);
        }
        if (r7.f68493 != null) {
            m69283(r7.f68493, m69291(cursor), 4);
        }
        if (r7.f68496 != null) {
            m69283(r7.f68496, m69279(cursor), 8);
        }
        int i3 = this.f68509;
        if (i3 == 2 || (i3 == 1 && (i2 & 1) != 0)) {
            r7.f68497.setVisibility(0);
            r7.f68497.setTag(r7.f68495.getText());
            r7.f68497.setOnClickListener(this);
            return;
        }
        r7.f68497.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f68504.̙̖((CharSequence) tag);
        }
    }

    /* renamed from: ̗̖̖  reason: not valid java name and contains not printable characters */
    private CharSequence m72969(CharSequence charSequence) {
        if (this.f68514 == null) {
            TypedValue typedValue = new TypedValue();
            this.mContext.getTheme().resolveAttribute(C22897.textColorSearchUrl, typedValue, true);
            this.f68514 = this.mContext.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f68514, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    /* renamed from: ̗ */
    private void m69282(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    /* renamed from: ̖ */
    private Drawable m69291(Cursor cursor) {
        int i = this.f68505;
        if (i == -1) {
            return null;
        }
        Drawable drawable = m72968(cursor.getString(i));
        return drawable != null ? drawable : m69280(cursor);
    }

    /* renamed from: ̗̙ */
    private Drawable m69279(Cursor cursor) {
        int i = this.f68503;
        if (i == -1) {
            return null;
        }
        return m72968(cursor.getString(i));
    }

    /* renamed from: ̗ */
    private void m69283(ImageView imageView, Drawable drawable, int i) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    @Override // android.support.p019v4.widget.CursorAdapter, android.support.p019v4.widget.CursorFilter.CursorFilterClient
    public CharSequence convertToString(Cursor cursor) {
        String str;
        String str2;
        if (cursor == null) {
            return null;
        }
        String str3 = m69285(cursor, CryptoBox.decrypt("E908104FE98EE7B16B5E23FC25723303CD4BC900724BB804"));
        if (str3 != null) {
            return str3;
        }
        if (this.f68512.shouldRewriteQueryFromData() && (str2 = m69285(cursor, CryptoBox.decrypt("E908104FE98EE7B1C7B80D0D6D9B8F2F2A7284D393760A71"))) != null) {
            return str2;
        }
        if (!this.f68512.shouldRewriteQueryFromText() || (str = m69285(cursor, CryptoBox.decrypt("E908104FE98EE7B1A0CF320AB0CB829C"))) == null) {
            return null;
        }
        return str;
    }

    @Override // android.support.p019v4.widget.CursorAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w(CryptoBox.decrypt("BBE315E1B3B605AC1F91D9F6678A03A023315AC75306C610"), CryptoBox.decrypt("F6C7C94B7E9A0DF37A95D5ABB8A103CA6F067CCB8E6555B341098FFC6A81497A74013656BDF93C4C66E451BB405F7B82"), e);
            View newView = newView(this.mContext, this.mCursor, viewGroup);
            if (newView != null) {
                ((C22622) newView.getTag()).f68495.setText(e.toString());
            }
            return newView;
        }
    }

    @Override // android.support.p019v4.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w(CryptoBox.decrypt("BBE315E1B3B605AC1F91D9F6678A03A023315AC75306C610"), CryptoBox.decrypt("F6C7C94B7E9A0DF37A95D5ABB8A103CA6F067CCB8E6555B341098FFC6A81497A74013656BDF93C4C66E451BB405F7B82"), e);
            View newDropDownView = newDropDownView(this.mContext, this.mCursor, viewGroup);
            if (newDropDownView != null) {
                ((C22622) newDropDownView.getTag()).f68495.setText(e.toString());
            }
            return newDropDownView;
        }
    }

    /* renamed from: ̗̖̖  reason: not valid java name and contains not printable characters */
    private Drawable m72968(String str) {
        if (str == null || str.isEmpty() || CryptoBox.decrypt("16ABC304991985C4").equals(str)) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(str);
            String str2 = CryptoBox.decrypt("F955D6CD6E76262A8D140E9F3F4953EA7EE6336EAFB95914") + this.f68510.getPackageName() + CryptoBox.decrypt("4FDBC99B24439AE6") + parseInt;
            Drawable drawable = m72970(str2);
            if (drawable != null) {
                return drawable;
            }
            Drawable drawable2 = ContextCompat.getDrawable(this.f68510, parseInt);
            m69281(str2, drawable2);
            return drawable2;
        } catch (Resources.NotFoundException unused) {
            Log.w(CryptoBox.decrypt("BBE315E1B3B605AC1F91D9F6678A03A023315AC75306C610"), CryptoBox.decrypt("1482C440601A0283156406C9C6796E2D9CBF0024F26FC3F56C446FC8A652FD08") + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawable3 = m72970(str);
            if (drawable3 != null) {
                return drawable3;
            }
            Drawable drawable4 = m69284(Uri.parse(str));
            m69281(str, drawable4);
            return drawable4;
        }
    }

    /* renamed from: ̗ */
    private Drawable m69284(Uri uri) {
        try {
            if (CryptoBox.decrypt("F955D6CD6E76262A8D140E9F3F4953EACDE4AC187CED40CF").equals(uri.getScheme())) {
                try {
                    return m69290(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException(CryptoBox.decrypt("CDA265FC851FE040243391029EED45EBF6FD89EC65D79EF15195DFD627178E9C") + uri);
                }
            } else {
                InputStream openInputStream = this.f68510.getContentResolver().openInputStream(uri);
                if (openInputStream != null) {
                    Drawable createFromStream = Drawable.createFromStream(openInputStream, null);
                    try {
                        openInputStream.close();
                    } catch (IOException e) {
                        String decrypt = CryptoBox.decrypt("BBE315E1B3B605AC1F91D9F6678A03A023315AC75306C610");
                        Log.e(decrypt, CryptoBox.decrypt("83BB4861CEE5E789CFC46BC6080C72B25C79B8184D88441AB92411B4AF8D7F10") + uri, e);
                    }
                    return createFromStream;
                }
                throw new FileNotFoundException(CryptoBox.decrypt("D458B7B6F779CA2F00465E804C6B8746") + uri);
            }
        } catch (FileNotFoundException e2) {
            String decrypt2 = CryptoBox.decrypt("BBE315E1B3B605AC1F91D9F6678A03A023315AC75306C610");
            Log.w(decrypt2, CryptoBox.decrypt("7BBC632AF76959F95D560C5559AA948D75FAA5AD60490472") + uri + CryptoBox.decrypt("F8D9E9D79C5E2784") + e2.getMessage());
            return null;
        }
        String decrypt22 = CryptoBox.decrypt("BBE315E1B3B605AC1F91D9F6678A03A023315AC75306C610");
        Log.w(decrypt22, CryptoBox.decrypt("7BBC632AF76959F95D560C5559AA948D75FAA5AD60490472") + uri + CryptoBox.decrypt("F8D9E9D79C5E2784") + e2.getMessage());
        return null;
    }

    /* renamed from: ̗̗̙  reason: not valid java name and contains not printable characters */
    private Drawable m72970(String str) {
        Drawable.ConstantState constantState = this.f68507.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    /* renamed from: ̗ */
    private void m69281(String str, Drawable drawable) {
        if (drawable != null) {
            this.f68507.put(str, drawable.getConstantState());
        }
    }

    /* renamed from: ̗̗ */
    private Drawable m69280(Cursor cursor) {
        Drawable drawable = m69288(this.f68512.getSearchActivity());
        return drawable != null ? drawable : this.mContext.getPackageManager().getDefaultActivityIcon();
    }

    /* renamed from: ̗ */
    private Drawable m69288(ComponentName componentName) {
        String flattenToShortString = componentName.flattenToShortString();
        Drawable.ConstantState constantState = null;
        if (this.f68507.containsKey(flattenToShortString)) {
            Drawable.ConstantState constantState2 = this.f68507.get(flattenToShortString);
            if (constantState2 == null) {
                return null;
            }
            return constantState2.newDrawable(this.f68510.getResources());
        }
        Drawable activityIcon = getActivityIcon(componentName);
        if (activityIcon != null) {
            constantState = activityIcon.getConstantState();
        }
        this.f68507.put(flattenToShortString, constantState);
        return activityIcon;
    }

    private Drawable getActivityIcon(ComponentName componentName) {
        PackageManager packageManager = this.mContext.getPackageManager();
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
            String decrypt = CryptoBox.decrypt("BBE315E1B3B605AC1F91D9F6678A03A023315AC75306C610");
            Log.w(decrypt, CryptoBox.decrypt("A2B2098CDD5139B413ABCA7C42C86139BD9BA519753DF305") + iconResource + CryptoBox.decrypt("A9B278C5DDF0458C") + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            Log.w(CryptoBox.decrypt("BBE315E1B3B605AC1F91D9F6678A03A023315AC75306C610"), e.toString());
            return null;
        }
    }

    /* renamed from: ̗ */
    public static String m69285(Cursor cursor, String str) {
        return m69286(cursor, cursor.getColumnIndex(str));
    }

    /* renamed from: ̗ */
    private static String m69286(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception e) {
            Log.e(CryptoBox.decrypt("BBE315E1B3B605AC1F91D9F6678A03A023315AC75306C610"), CryptoBox.decrypt("01B8D722A901FCBEBC00C9CA58670F0F4746E997802D3D86D7D24F716DA44EC8BD57AE50245BB534B633446EED0CB65C6A5736380634C18071431E40AE716B35057C3D9347E948ABE2345D04AAE10F8C968ACB3736A05661"), e);
            return null;
        }
    }

    /* renamed from: ̖ */
    Drawable m69290(Uri uri) throws FileNotFoundException {
        int parseInt;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            try {
                Resources resourcesForApplication = this.mContext.getPackageManager().getResourcesForApplication(authority);
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments != null) {
                    int size = pathSegments.size();
                    if (size == 1) {
                        try {
                            parseInt = Integer.parseInt(pathSegments.get(0));
                        } catch (NumberFormatException unused) {
                            throw new FileNotFoundException(CryptoBox.decrypt("719E511B27C7ACD71A9C1EABFEEC59BC0B90DA03C87A8BFC953FE8B30E8D9ADA4A0E474D7BA2187BDF78F41201175574") + uri);
                        }
                    } else if (size == 2) {
                        parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
                    } else {
                        throw new FileNotFoundException(CryptoBox.decrypt("0738727C7F18A1225B636EAF9A2C32A380ACC0CB09CAFC85B52AD226D8CFB5DC") + uri);
                    }
                    if (parseInt != 0) {
                        return resourcesForApplication.getDrawable(parseInt);
                    }
                    throw new FileNotFoundException(CryptoBox.decrypt("C38D4B5114DD8F8D3C03F90CB0C40842D266C702D7B81501") + uri);
                }
                throw new FileNotFoundException(CryptoBox.decrypt("8EE5A448797003E29EC3AF0626FBF988") + uri);
            } catch (PackageManager.NameNotFoundException unused2) {
                throw new FileNotFoundException(CryptoBox.decrypt("F670E625DE834B42DD7064CA487E66BCCEB527B04E29E759556AD6B05D34D23B1FBA415A7B2DCC36") + uri);
            }
        } else {
            throw new FileNotFoundException(CryptoBox.decrypt("E1D11AFBC3722C21019579BB2596D9FF") + uri);
        }
    }

    /* renamed from: ̗ */
    Cursor m69289(SearchableInfo searchableInfo, String str, int i) {
        String suggestAuthority;
        String[] strArr;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme(CryptoBox.decrypt("BE295176021BD4EF")).authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath(CryptoBox.decrypt("7445B5241642B8865D82B3836ED2EF504F44420A1ED1E18D"));
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
            strArr = null;
        }
        if (i > 0) {
            fragment.appendQueryParameter(CryptoBox.decrypt("52E19B48DB6C73D5"), String.valueOf(i));
        }
        return this.mContext.getContentResolver().query(fragment.build(), null, suggestSelection, strArr, null);
    }
}
