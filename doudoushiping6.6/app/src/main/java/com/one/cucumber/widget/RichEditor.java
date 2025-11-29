package com.one.cucumber.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10637ar;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes4.dex */
public class RichEditor extends AppThemeWebView {

    /* renamed from: a */
    private static final String f37552a = "file:///android_asset/editor.html";

    /* renamed from: b */
    private static final String f37553b = "re-callback://";

    /* renamed from: c */
    private static final String f37554c = "re-state://";

    /* renamed from: d */
    private boolean f37555d;

    /* renamed from: e */
    private String f37556e;

    /* renamed from: f */
    private AbstractC10977d f37557f;

    /* renamed from: g */
    private AbstractC10976c f37558g;

    /* renamed from: h */
    private AbstractC10974a f37559h;

    /* loaded from: classes4.dex */
    public enum Type {
        BOLD,
        ITALIC,
        SUBSCRIPT,
        SUPERSCRIPT,
        STRIKETHROUGH,
        UNDERLINE,
        H1,
        H2,
        H3,
        H4,
        H5,
        H6,
        ORDEREDLIST,
        UNORDEREDLIST,
        JUSTIFYCENTER,
        JUSTIFYFULL,
        JUSTIFYLEFT,
        JUSTIFYRIGHT
    }

    /* renamed from: com.one.cucumber.widget.RichEditor$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10974a {
        /* renamed from: a */
        void m35166a(boolean z);
    }

    /* renamed from: com.one.cucumber.widget.RichEditor$c */
    /* loaded from: classes4.dex */
    public interface AbstractC10976c {
        /* renamed from: a */
        void m35165a(String str, List<Type> list);
    }

    /* renamed from: com.one.cucumber.widget.RichEditor$d */
    /* loaded from: classes4.dex */
    public interface AbstractC10977d {
        /* renamed from: a */
        void m35164a(String str);
    }

    public RichEditor(Context context) {
        this(context, null);
    }

    public RichEditor(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842885);
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public RichEditor(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f37555d = false;
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        getSettings().setJavaScriptEnabled(true);
        setWebChromeClient(new WebChromeClient());
        setWebViewClient(m35196a());
        loadUrl(f37552a);
        m35194a(context, attributeSet);
    }

    /* renamed from: a */
    protected C10975b m35196a() {
        return new C10975b();
    }

    public void setOnTextChangeListener(AbstractC10977d dVar) {
        this.f37557f = dVar;
    }

    public void setOnDecorationChangeListener(AbstractC10976c cVar) {
        this.f37558g = cVar;
    }

    public void setOnInitialLoadListener(AbstractC10974a aVar) {
        this.f37559h = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m35169g(String str) {
        this.f37556e = str.replaceFirst(f37553b, "");
        AbstractC10977d dVar = this.f37557f;
        if (dVar != null) {
            dVar.m35164a(this.f37556e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m35168h(String str) {
        Type[] values;
        String upperCase = str.replaceFirst(f37554c, "").toUpperCase(Locale.ENGLISH);
        ArrayList arrayList = new ArrayList();
        for (Type type : Type.values()) {
            if (TextUtils.indexOf(upperCase, type.name()) != -1) {
                arrayList.add(type);
            }
        }
        AbstractC10976c cVar = this.f37558g;
        if (cVar != null) {
            cVar.m35165a(upperCase, arrayList);
        }
    }

    /* renamed from: a */
    private void m35194a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842927});
        int i = obtainStyledAttributes.getInt(0, -1);
        if (i == 1) {
            m35171f("javascript:RE.setTextAlign(\"center\")");
        } else if (i == 3) {
            m35171f("javascript:RE.setTextAlign(\"left\")");
        } else if (i == 5) {
            m35171f("javascript:RE.setTextAlign(\"right\")");
        } else if (i == 48) {
            m35171f("javascript:RE.setVerticalAlign(\"top\")");
        } else if (i == 80) {
            m35171f("javascript:RE.setVerticalAlign(\"bottom\")");
        } else if (i == 16) {
            m35171f("javascript:RE.setVerticalAlign(\"middle\")");
        } else if (i == 17) {
            m35171f("javascript:RE.setVerticalAlign(\"middle\")");
            m35171f("javascript:RE.setTextAlign(\"center\")");
        }
        obtainStyledAttributes.recycle();
    }

    public void setHtml(String str) {
        if (str == null) {
            str = "";
        }
        try {
            m35171f("javascript:RE.setHtml('" + URLEncoder.encode(str, "UTF-8") + "');");
        } catch (UnsupportedEncodingException unused) {
        }
        this.f37556e = str;
    }

    public String getHtml() {
        return this.f37556e;
    }

    public void setEditorFontColor(int i) {
        String a = m35195a(i);
        m35171f("javascript:RE.setBaseTextColor('" + a + "');");
    }

    public void setEditorFontSize(int i) {
        m35171f("javascript:RE.setBaseFontSize('" + i + "px');");
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        m35171f("javascript:RE.setPadding('" + i + "px', '" + i2 + "px', '" + i3 + "px', '" + i4 + "px');");
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        setPadding(i, i2, i3, i4);
    }

    public void setEditorBackgroundColor(int i) {
        setBackgroundColor(i);
    }

    @Override // android.webkit.WebView, android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        Bitmap a = C10637ar.m36540a(getContext(), i);
        String a2 = C10637ar.m36539a(a);
        a.recycle();
        m35171f("javascript:RE.setBackgroundImage('url(data:image/png;base64," + a2 + ")');");
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        Bitmap a = C10637ar.m36538a(drawable);
        String a2 = C10637ar.m36539a(a);
        a.recycle();
        m35171f("javascript:RE.setBackgroundImage('url(data:image/png;base64," + a2 + ")');");
    }

    public void setBackground(String str) {
        m35171f("javascript:RE.setBackgroundImage('url(" + str + ")');");
    }

    public void setEditorWidth(int i) {
        m35171f("javascript:RE.setWidth('" + i + "px');");
    }

    public void setEditorHeight(int i) {
        m35171f("javascript:RE.setHeight('" + i + "px');");
    }

    public void setPlaceholder(String str) {
        m35171f("javascript:RE.setPlaceholder('" + str + "');");
    }

    public void setInputEnabled(Boolean bool) {
        m35171f("javascript:RE.setInputEnabled(" + bool + ")");
    }

    /* renamed from: b */
    public void m35182b(String str) {
        m35171f("javascript:" + ("(function() {    var head  = document.getElementsByTagName(\"head\")[0];    var link  = document.createElement(\"link\");    link.rel  = \"stylesheet\";    link.type = \"text/css\";    link.href = \"" + str + "\";    link.media = \"all\";    head.appendChild(link);}) ();") + "");
    }

    /* renamed from: b */
    public void m35185b() {
        m35171f("javascript:RE.undo();");
    }

    /* renamed from: c */
    public void m35178c() {
        m35171f("javascript:RE.redo();");
    }

    public void setBold() {
        m35171f("javascript:RE.setBold();");
    }

    public void setItalic() {
        m35171f("javascript:RE.setItalic();");
    }

    public void setSubscript() {
        m35171f("javascript:RE.setSubscript();");
    }

    public void setSuperscript() {
        m35171f("javascript:RE.setSuperscript();");
    }

    public void setStrikeThrough() {
        m35171f("javascript:RE.setStrikeThrough();");
    }

    public void setUnderline() {
        m35171f("javascript:RE.setUnderline();");
    }

    public void setTextColor(int i) {
        m35171f("javascript:RE.prepareInsert();");
        String a = m35195a(i);
        m35171f("javascript:RE.setTextColor('" + a + "');");
    }

    public void setTextBackgroundColor(int i) {
        m35171f("javascript:RE.prepareInsert();");
        String a = m35195a(i);
        m35171f("javascript:RE.setTextBackgroundColor('" + a + "');");
    }

    public void setFontSize(int i) {
        if (i > 7 || i < 1) {
            C10624ag.m36653d("RichEditor", "Font size should have a value between 1-7");
        }
        m35171f("javascript:RE.setFontSize('" + i + "');");
    }

    /* renamed from: d */
    public void m35176d() {
        m35171f("javascript:RE.removeFormat();");
    }

    public void setHeading(int i) {
        m35171f("javascript:RE.setHeading('" + i + "');");
    }

    public void setIndent() {
        m35171f("javascript:RE.setIndent();");
    }

    public void setOutdent() {
        m35171f("javascript:RE.setOutdent();");
    }

    public void setAlignLeft() {
        m35171f("javascript:RE.setJustifyLeft();");
    }

    public void setAlignCenter() {
        m35171f("javascript:RE.setJustifyCenter();");
    }

    public void setAlignRight() {
        m35171f("javascript:RE.setJustifyRight();");
    }

    public void setBlockquote() {
        m35171f("javascript:RE.setBlockquote();");
    }

    public void setBullets() {
        m35171f("javascript:RE.setBullets();");
    }

    public void setNumbers() {
        m35171f("javascript:RE.setNumbers();");
    }

    /* renamed from: a */
    public void m35188a(String str, String str2) {
        m35171f("javascript:RE.prepareInsert();");
        m35171f("javascript:RE.insertImage('" + str + "', '" + str2 + "');");
    }

    /* renamed from: a */
    public void m35187a(String str, String str2, int i) {
        m35171f("javascript:RE.prepareInsert();");
        m35171f("javascript:RE.insertImageW('" + str + "', '" + str2 + "','" + i + "');");
    }

    /* renamed from: a */
    public void m35186a(String str, String str2, int i, int i2) {
        m35171f("javascript:RE.prepareInsert();");
        m35171f("javascript:RE.insertImageWH('" + str + "', '" + str2 + "','" + i + "', '" + i2 + "');");
    }

    /* renamed from: c */
    public void m35177c(String str) {
        m35171f("javascript:RE.prepareInsert();");
        m35171f("javascript:RE.insertVideo('" + str + "');");
    }

    /* renamed from: a */
    public void m35190a(String str, int i) {
        m35171f("javascript:RE.prepareInsert();");
        m35171f("javascript:RE.insertVideoW('" + str + "', '" + i + "');");
    }

    /* renamed from: a */
    public void m35189a(String str, int i, int i2) {
        m35171f("javascript:RE.prepareInsert();");
        m35171f("javascript:RE.insertVideoWH('" + str + "', '" + i + "', '" + i2 + "');");
    }

    /* renamed from: d */
    public void m35175d(String str) {
        m35171f("javascript:RE.prepareInsert();");
        m35171f("javascript:RE.insertAudio('" + str + "');");
    }

    /* renamed from: e */
    public void m35173e(String str) {
        m35171f("javascript:RE.prepareInsert();");
        m35171f("javascript:RE.insertYoutubeVideo('" + str + "');");
    }

    /* renamed from: b */
    public void m35181b(String str, int i) {
        m35171f("javascript:RE.prepareInsert();");
        m35171f("javascript:RE.insertYoutubeVideoW('" + str + "', '" + i + "');");
    }

    /* renamed from: b */
    public void m35180b(String str, int i, int i2) {
        m35171f("javascript:RE.prepareInsert();");
        m35171f("javascript:RE.insertYoutubeVideoWH('" + str + "', '" + i + "', '" + i2 + "');");
    }

    /* renamed from: b */
    public void m35179b(String str, String str2) {
        m35171f("javascript:RE.prepareInsert();");
        m35171f("javascript:RE.insertLink('" + str + "', '" + str2 + "');");
    }

    /* renamed from: e */
    public void m35174e() {
        m35171f("javascript:RE.prepareInsert();");
        m35171f("javascript:RE.setTodo('" + C10637ar.m36541a() + "');");
    }

    /* renamed from: f */
    public void m35172f() {
        requestFocus();
        m35171f("javascript:RE.focus();");
    }

    /* renamed from: g */
    public void m35170g() {
        m35171f("javascript:RE.blurFocus();");
    }

    /* renamed from: a */
    private String m35195a(int i) {
        return String.format("#%06X", Integer.valueOf(i & 16777215));
    }

    /* renamed from: f */
    protected void m35171f(final String str) {
        if (this.f37555d) {
            m35167i(str);
        } else {
            postDelayed(new Runnable() { // from class: com.one.cucumber.widget.RichEditor.1
                @Override // java.lang.Runnable
                public void run() {
                    RichEditor.this.m35171f(str);
                }
            }, 100L);
        }
    }

    /* renamed from: i */
    private void m35167i(String str) {
        if (Build.VERSION.SDK_INT >= 19) {
            evaluateJavascript(str, null);
        } else {
            loadUrl(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.one.cucumber.widget.RichEditor$b */
    /* loaded from: classes4.dex */
    public class C10975b extends WebViewClient {
        protected C10975b() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            RichEditor.this.f37555d = str.equalsIgnoreCase(RichEditor.f37552a);
            if (RichEditor.this.f37559h != null) {
                RichEditor.this.f37559h.m35166a(RichEditor.this.f37555d);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            String decode = Uri.decode(str);
            if (TextUtils.indexOf(str, RichEditor.f37553b) == 0) {
                RichEditor.this.m35169g(decode);
                return true;
            } else if (TextUtils.indexOf(str, RichEditor.f37554c) != 0) {
                return super.shouldOverrideUrlLoading(webView, str);
            } else {
                RichEditor.this.m35168h(decode);
                return true;
            }
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            String uri = webResourceRequest.getUrl().toString();
            String decode = Uri.decode(uri);
            if (TextUtils.indexOf(uri, RichEditor.f37553b) == 0) {
                RichEditor.this.m35169g(decode);
                return true;
            } else if (TextUtils.indexOf(uri, RichEditor.f37554c) != 0) {
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
            } else {
                RichEditor.this.m35168h(decode);
                return true;
            }
        }
    }
}
