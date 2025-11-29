package co.tinode.tinodesdk.media;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.content.res.AppCompatResources;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.LineHeightSpan;
import android.text.style.ParagraphStyle;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.basic.advancedluban.Luban;
import co.tinode.tinodesdk.model.Drafty;
import co.tinode.tinodesdk.p041db.StoredMessage;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.alipay.sdk.util.C2794j;
import com.one.cucumber.utils.C10723w;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class SpanFormatter implements Drafty.Formatter<TreeNode> {
    private static final float FORM_LINE_SPACING = 1.5f;
    private static final String TAG = "SpanFormatter";
    private final ClickListener mClicker;
    private final TextView mContainer;
    private final float mFontSize;
    private final int mViewport;

    /* loaded from: classes2.dex */
    public interface ClickListener {
        void onClick(String str, Map<String, Object> map);
    }

    private SpanFormatter(TextView textView, ClickListener clickListener) {
        this.mContainer = textView;
        this.mViewport = textView.getMaxWidth();
        this.mFontSize = textView.getTextSize();
        this.mClicker = clickListener;
    }

    public static Spanned toSpanned(TextView textView, Drafty drafty, ClickListener clickListener) {
        if (drafty == null) {
            return new SpannedString("");
        }
        if (drafty.isPlain()) {
            return new SpannedString(drafty.toString());
        }
        return ((TreeNode) drafty.format(new SpanFormatter(textView, clickListener))).toSpanned();
    }

    public static Drafty.Entity getEntityByTp(StoredMessage storedMessage, String str) {
        Drafty.Entity[] entities;
        Drafty drafty = storedMessage.content;
        if (drafty == null || str == null || (entities = drafty.getEntities()) == null) {
            return null;
        }
        for (Drafty.Entity entity : entities) {
            if (!(entity == null || entity.f3958tp == null || !entity.f3958tp.equals(str) || entity.data == null)) {
                return entity;
            }
        }
        return null;
    }

    public static Map<String, Object> parseReply(StoredMessage storedMessage) {
        HashMap hashMap = new HashMap();
        if (JCCoreApplication.getAppContext() == null || storedMessage.content == null) {
            return hashMap;
        }
        Drafty.DraftyType draftyType = getDraftyType(storedMessage);
        String str = "";
        if (draftyType == Drafty.DraftyType.SENT_TEXT || draftyType == Drafty.DraftyType.RECV_TEXT) {
            hashMap.put("to", storedMessage.from);
            if (storedMessage.msgType == 2) {
                hashMap.put("text", storedMessage.getJsonString("welcome"));
            } else if (storedMessage.msgType == 12) {
                hashMap.put("text", storedMessage.getJsonString(C16398a.f51310e));
            } else {
                if (!(storedMessage.content == null || storedMessage.content.txt == null)) {
                    str = storedMessage.content.txt;
                }
                hashMap.put("text", str);
            }
            hashMap.put(TopicDb.COLUMN_NAME_SEQ, Integer.valueOf(storedMessage.seq));
        } else {
            String str2 = null;
            if (draftyType == Drafty.DraftyType.SENT_IMAGE || draftyType == Drafty.DraftyType.RECV_IMAGE) {
                Drafty.Entity entityByTp = getEntityByTp(storedMessage, "IM");
                if (!(entityByTp == null || entityByTp.getData() == null)) {
                    str2 = str + entityByTp.getData().get("val");
                }
                hashMap.put("to", storedMessage.from);
                hashMap.put(TopicDb.COLUMN_NAME_SEQ, Integer.valueOf(storedMessage.seq));
                hashMap.put("reVal", Luban.fileToBase64(Luban.compressBase64(JCCoreApplication.getAppContext(), str2).putGear(4).setMaxSize(20).setMaxWidth(120).setMaxHeight(100).asObservable().m15165g().getAbsolutePath()));
            } else if (draftyType == Drafty.DraftyType.SENT_IMAGE_SOURCE || draftyType == Drafty.DraftyType.RECV_IMAGE_SOURCE) {
                Drafty.Entity entityByTp2 = getEntityByTp(storedMessage, "IM");
                if (!(entityByTp2 == null || entityByTp2.getData() == null)) {
                    str2 = str + entityByTp2.getData().get("val");
                }
                hashMap.put("to", storedMessage.from);
                hashMap.put(TopicDb.COLUMN_NAME_SEQ, Integer.valueOf(storedMessage.seq));
                hashMap.put("reVal", Luban.fileToBase64(Luban.compressBase64(JCCoreApplication.getAppContext(), str2).putGear(4).setMaxSize(20).setMaxWidth(120).setMaxHeight(100).asObservable().m15165g().getAbsolutePath()));
            } else if (draftyType == Drafty.DraftyType.SENT_REPLY_TEXT || draftyType == Drafty.DraftyType.RECV_REPLY_TEXT) {
                hashMap.put("to", storedMessage.from);
                if (!(storedMessage.content == null || storedMessage.content.txt == null)) {
                    str = storedMessage.content.txt;
                }
                hashMap.put("text", str);
                hashMap.put(TopicDb.COLUMN_NAME_SEQ, Integer.valueOf(storedMessage.seq));
            } else if (draftyType == Drafty.DraftyType.SENT_REPLY_IMAGE || draftyType == Drafty.DraftyType.RECV_REPLY_IMAGE) {
                Drafty.Entity entityByTp3 = getEntityByTp(storedMessage, "IM");
                if (!(entityByTp3 == null || entityByTp3.getData() == null)) {
                    str2 = str + entityByTp3.getData().get("val");
                }
                hashMap.put("to", storedMessage.from);
                hashMap.put(TopicDb.COLUMN_NAME_SEQ, Integer.valueOf(storedMessage.seq));
                hashMap.put("reVal", Luban.fileToBase64(Luban.compressBase64(JCCoreApplication.getAppContext(), str2).putGear(4).setMaxSize(20).setMaxWidth(120).setMaxHeight(100).asObservable().m15165g().getAbsolutePath()));
            } else if (draftyType == Drafty.DraftyType.SENT_REPLY_IMAGE_SOURCE || draftyType == Drafty.DraftyType.RECV_REPLY_IMAGE_SOURCE) {
                Drafty.Entity entityByTp4 = getEntityByTp(storedMessage, "IM");
                if (!(entityByTp4 == null || entityByTp4.getData() == null)) {
                    str2 = str + entityByTp4.getData().get("val");
                }
                hashMap.put("to", storedMessage.from);
                hashMap.put(TopicDb.COLUMN_NAME_SEQ, Integer.valueOf(storedMessage.seq));
                hashMap.put("reVal", Luban.fileToBase64(Luban.compressBase64(JCCoreApplication.getAppContext(), str2).putGear(4).setMaxSize(20).setMaxWidth(120).setMaxHeight(100).asObservable().m15165g().getAbsolutePath()));
            }
        }
        return hashMap;
    }

    public static Drafty.DraftyType getDraftyType(StoredMessage storedMessage) {
        boolean isMine = storedMessage.isMine();
        Drafty drafty = storedMessage.content;
        if (drafty == null) {
            return isMine ? Drafty.DraftyType.SENT_TEXT : Drafty.DraftyType.RECV_TEXT;
        }
        Drafty.Entity[] entities = drafty.getEntities();
        if (entities == null) {
            return isMine ? Drafty.DraftyType.SENT_TEXT : Drafty.DraftyType.RECV_TEXT;
        }
        Drafty.Entity entity = null;
        boolean z = false;
        Drafty.Entity entity2 = null;
        Drafty.Entity entity3 = null;
        for (Drafty.Entity entity4 : entities) {
            if (!(entity4 == null || entity4.f3958tp == null)) {
                String str = entity4.f3958tp;
                char c = 65535;
                int hashCode = str.hashCode();
                if (hashCode != 2340) {
                    if (hashCode == 2622 && str.equals("RP")) {
                        c = 1;
                    }
                } else if (str.equals("IM")) {
                    c = 0;
                }
                if (c == 0) {
                    entity3 = entity4;
                } else if (c == 1) {
                    entity2 = entity4;
                }
            }
        }
        if (drafty.txt != null) {
            JCCoreHttpInterface.isNull(drafty.txt.trim());
        }
        if (entity2 == null || (entity2.data != null && !entity2.data.isEmpty())) {
            entity = entity2;
        }
        if (entity == null) {
            if (entity3 == null) {
                return isMine ? Drafty.DraftyType.SENT_TEXT : Drafty.DraftyType.RECV_TEXT;
            }
            if (entity3.getData() != null) {
                if (!JCCoreHttpInterface.isNull("" + entity3.getData().get("ref"))) {
                    z = true;
                }
            }
            return z ? isMine ? Drafty.DraftyType.SENT_IMAGE_SOURCE : Drafty.DraftyType.RECV_IMAGE_SOURCE : isMine ? Drafty.DraftyType.SENT_IMAGE : Drafty.DraftyType.RECV_IMAGE;
        } else if (entity3 == null) {
            return isMine ? Drafty.DraftyType.SENT_REPLY_TEXT : Drafty.DraftyType.RECV_REPLY_TEXT;
        } else {
            if (entity3.getData() != null) {
                if (!JCCoreHttpInterface.isNull("" + entity3.getData().get("ref"))) {
                    z = true;
                }
            }
            return z ? isMine ? Drafty.DraftyType.SENT_REPLY_IMAGE_SOURCE : Drafty.DraftyType.RECV_REPLY_IMAGE_SOURCE : isMine ? Drafty.DraftyType.SENT_REPLY_IMAGE : Drafty.DraftyType.RECV_REPLY_IMAGE;
        }
    }

    public static boolean isText(StoredMessage storedMessage) {
        Drafty.DraftyType draftyType = getDraftyType(storedMessage);
        return draftyType == Drafty.DraftyType.SENT_TEXT || draftyType == Drafty.DraftyType.RECV_TEXT || draftyType == Drafty.DraftyType.SENT_REPLY_TEXT || draftyType == Drafty.DraftyType.RECV_REPLY_TEXT;
    }

    public static boolean isText(Drafty drafty) {
        Drafty.Entity[] entities;
        if (drafty == null || drafty.isPlain() || (entities = drafty.getEntities()) == null) {
            return true;
        }
        for (Drafty.Entity entity : entities) {
            if (!(entity == null || entity.f3958tp == null)) {
                String str = entity.f3958tp;
                char c = 65535;
                if (str.hashCode() == 2340 && str.equals("IM")) {
                    c = 0;
                }
                if (c == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean hasClickableSpans(Drafty drafty) {
        Drafty.Entity[] entities;
        if (drafty == null || (entities = drafty.getEntities()) == null) {
            return false;
        }
        for (Drafty.Entity entity : entities) {
            if (!(entity == null || entity.f3958tp == null)) {
                String str = entity.f3958tp;
                char c = 65535;
                int hashCode = str.hashCode();
                if (hashCode != 2124) {
                    if (hashCode != 2227) {
                        if (hashCode != 2316) {
                            if (hashCode != 2340) {
                                if (hashCode != 2434) {
                                    if (hashCode == 2465 && str.equals("MN")) {
                                        c = 2;
                                    }
                                } else if (str.equals("LN")) {
                                    c = 1;
                                }
                            } else if (str.equals("IM")) {
                                c = 4;
                            }
                        } else if (str.equals("HT")) {
                            c = 3;
                        }
                    } else if (str.equals("EX")) {
                        c = 5;
                    }
                } else if (str.equals("BN")) {
                    c = 0;
                }
                if (c == 0 || c == 1 || c == 2 || c == 3 || c == 4 || c == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private co.tinode.tinodesdk.media.SpanFormatter.TreeNode handleImage(android.content.Context r9, java.lang.Object r10, final java.util.Map<java.lang.String, java.lang.Object> r11) {
        /*
            Method dump skipped, instructions count: 195
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: co.tinode.tinodesdk.media.SpanFormatter.handleImage(android.content.Context, java.lang.Object, java.util.Map):co.tinode.tinodesdk.media.SpanFormatter$TreeNode");
    }

    private TreeNode handleAttachment(Context context, Object obj, final Map<String, Object> map) {
        String str;
        TreeNode treeNode = new TreeNode();
        if (map != null) {
            try {
                if ("application/json".equals((String) map.get("mime"))) {
                    return null;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
            treeNode.addNode("\n");
            Drawable drawable = AppCompatResources.getDrawable(context, C1908R.C1910drawable.jccore_ic_insert_drive_file);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            ImageSpan imageSpan = new ImageSpan(drawable, 0);
            Rect bounds = imageSpan.getDrawable().getBounds();
            treeNode.addNode(new SubscriptSpan(), new TreeNode(imageSpan, ConstantUtils.PLACEHOLDER_STR_ONE));
            try {
                str = (String) map.get("name");
            } catch (ClassCastException | NullPointerException unused2) {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                str = "tinode_file_attachment";
            } else if (str.length() > 32) {
                str = str.substring(0, 16) + "..." + str.substring(str.length() - 16);
            }
            treeNode.addNode(new TypefaceSpan("monospace"), str);
            if (this.mClicker != null) {
                treeNode.addNode("\n");
                TreeNode treeNode2 = new TreeNode();
                Drawable drawable2 = AppCompatResources.getDrawable(context, C1908R.C1910drawable.jccore_ic_file_download);
                drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
                treeNode2.addNode(new ImageSpan(drawable2, 0), ConstantUtils.PLACEHOLDER_STR_ONE);
                treeNode2.addNode(new TreeNode(new ClickableSpan() { // from class: co.tinode.tinodesdk.media.SpanFormatter.2
                    @Override // android.text.style.ClickableSpan
                    public void onClick(@AbstractC0208af View view) {
                        SpanFormatter.this.mClicker.onClick("EX", map);
                    }
                }, C10723w.f36414m));
                treeNode.addNode(new LeadingMarginSpan.Standard(bounds.width()), treeNode2);
            }
        }
        return treeNode;
    }

    private TreeNode handleButton(final Map<String, Object> map, Object obj) {
        TreeNode treeNode = new TreeNode(new BorderedSpan(this.mContainer.getContext(), this.mFontSize * FORM_LINE_SPACING), (CharSequence) null);
        TreeNode treeNode2 = new TreeNode(new LineHeightSpan() { // from class: co.tinode.tinodesdk.media.SpanFormatter.3
            @Override // android.text.style.LineHeightSpan
            public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                int i5 = (int) (((SpanFormatter.this.mFontSize * SpanFormatter.FORM_LINE_SPACING) - SpanFormatter.this.mFontSize) * 0.5f);
                fontMetricsInt.bottom += i5;
                fontMetricsInt.top -= i5;
            }
        }, (CharSequence) null);
        treeNode2.addNode(new URLSpan("") { // from class: co.tinode.tinodesdk.media.SpanFormatter.4
            @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
            public void onClick(View view) {
                if (SpanFormatter.this.mClicker != null) {
                    SpanFormatter.this.mClicker.onClick("BN", map);
                }
            }
        }, obj);
        treeNode.addNode(treeNode2);
        return treeNode;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // co.tinode.tinodesdk.model.Drafty.Formatter
    public TreeNode apply(String str, Map<String, Object> map, Object obj) {
        TreeNode treeNode;
        ClassCastException e;
        if (str == null) {
            return new TreeNode(obj);
        }
        char c = 65535;
        switch (str.hashCode()) {
            case 2124:
                if (str.equals("BN")) {
                    c = 11;
                    break;
                }
                break;
            case 2128:
                if (str.equals("BR")) {
                    c = 4;
                    break;
                }
                break;
            case 2156:
                if (str.equals("CO")) {
                    c = 3;
                    break;
                }
                break;
            case 2184:
                if (str.equals("DL")) {
                    c = 2;
                    break;
                }
                break;
            case 2216:
                if (str.equals("EM")) {
                    c = 1;
                    break;
                }
                break;
            case 2227:
                if (str.equals("EX")) {
                    c = '\n';
                    break;
                }
                break;
            case 2247:
                if (str.equals("FM")) {
                    c = '\f';
                    break;
                }
                break;
            case 2300:
                if (str.equals("HD")) {
                    c = '\b';
                    break;
                }
                break;
            case 2316:
                if (str.equals("HT")) {
                    c = 7;
                    break;
                }
                break;
            case 2340:
                if (str.equals("IM")) {
                    c = '\t';
                    break;
                }
                break;
            case 2434:
                if (str.equals("LN")) {
                    c = 5;
                    break;
                }
                break;
            case 2465:
                if (str.equals("MN")) {
                    c = 6;
                    break;
                }
                break;
            case 2629:
                if (str.equals("RW")) {
                    c = '\r';
                    break;
                }
                break;
            case 2657:
                if (str.equals("ST")) {
                    c = 0;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return new TreeNode(new StyleSpan(1), obj);
            case 1:
                return new TreeNode(new StyleSpan(2), obj);
            case 2:
                return new TreeNode(new StrikethroughSpan(), obj);
            case 3:
                return new TreeNode(new TypefaceSpan("monospace"), obj);
            case 4:
                return new TreeNode((CharSequence) "\n");
            case 5:
                return new TreeNode(obj);
            case 6:
            case 7:
            case '\b':
            default:
                return null;
            case '\t':
                return handleImage(this.mContainer.getContext(), obj, map);
            case '\n':
                return handleAttachment(this.mContainer.getContext(), obj, map);
            case 11:
                return handleButton(map, obj);
            case '\f':
                if (!(obj instanceof List)) {
                    return null;
                }
                try {
                    List list = (List) obj;
                    if (list.size() > 0) {
                        treeNode = new TreeNode();
                        try {
                            treeNode.addNode((TreeNode) list.get(0));
                            for (int i = 1; i < list.size(); i++) {
                                treeNode.addNode("\n");
                                treeNode.addNode((TreeNode) list.get(i));
                            }
                        } catch (ClassCastException e2) {
                            e = e2;
                            Log.i(TAG, "Exception", e);
                            if (treeNode == null) {
                            }
                            this.mContainer.setLineSpacing(this.mFontSize * FORM_LINE_SPACING, 0.0f);
                            return treeNode;
                        }
                    } else {
                        treeNode = null;
                    }
                } catch (ClassCastException e3) {
                    e = e3;
                    treeNode = null;
                }
                if (treeNode == null && treeNode.isEmpty()) {
                    return null;
                }
                this.mContainer.setLineSpacing(this.mFontSize * FORM_LINE_SPACING, 0.0f);
                return treeNode;
            case '\r':
                return new TreeNode(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class TreeNode {
        private CharacterStyle cStyle;
        private List<TreeNode> children;
        private ParagraphStyle pStyle;
        private CharSequence text;

        TreeNode() {
            this.cStyle = null;
            this.pStyle = null;
            this.text = null;
            this.children = null;
        }

        private TreeNode(CharacterStyle characterStyle, List<TreeNode> list) {
            this.cStyle = characterStyle;
            this.text = null;
            this.children = list;
        }

        private TreeNode(CharacterStyle characterStyle, CharSequence charSequence) {
            this.cStyle = characterStyle;
            this.text = charSequence;
            this.children = null;
        }

        private TreeNode(ParagraphStyle paragraphStyle, CharSequence charSequence) {
            this.pStyle = paragraphStyle;
            this.text = charSequence;
            this.children = null;
        }

        TreeNode(CharSequence charSequence) {
            this.text = charSequence;
        }

        TreeNode(Object obj) {
            assignContent(obj);
        }

        private void assignContent(Object obj) {
            if (obj != null) {
                if (obj instanceof CharSequence) {
                    this.text = (CharSequence) obj;
                } else if (obj instanceof List) {
                    this.children = (List) obj;
                } else if (obj instanceof TreeNode) {
                    if (this.children == null) {
                        this.children = new ArrayList();
                    }
                    this.children.add((TreeNode) obj);
                } else {
                    throw new IllegalArgumentException("Invalid content");
                }
            }
        }

        TreeNode(CharacterStyle characterStyle, Object obj) {
            this.cStyle = characterStyle;
            assignContent(obj);
        }

        TreeNode(ParagraphStyle paragraphStyle, Object obj) {
            this.pStyle = paragraphStyle;
            assignContent(obj);
        }

        void addNode(TreeNode treeNode) {
            if (treeNode != null) {
                if (this.children == null) {
                    this.children = new ArrayList();
                }
                this.children.add(treeNode);
            }
        }

        void addNode(CharSequence charSequence) {
            if (charSequence != null) {
                addNode(new TreeNode(charSequence));
            }
        }

        void addNode(CharacterStyle characterStyle, Object obj) {
            if (obj != null) {
                addNode(new TreeNode(characterStyle, obj));
            }
        }

        void addNode(ParagraphStyle paragraphStyle, Object obj) {
            if (obj != null) {
                addNode(new TreeNode(paragraphStyle, obj));
            }
        }

        boolean isEmpty() {
            List<TreeNode> list;
            CharSequence charSequence = this.text;
            return (charSequence == null || charSequence.equals("")) && ((list = this.children) == null || list.size() == 0);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            CharSequence charSequence = this.text;
            if (charSequence != null) {
                if (charSequence.equals("\n")) {
                    sb.append("text='BR'");
                } else {
                    sb.append("text='");
                    sb.append(this.text.toString());
                    sb.append("'");
                }
            } else if (this.children != null) {
                sb.append("children=[");
                for (TreeNode treeNode : this.children) {
                    sb.append(treeNode.toString());
                    sb.append(C16737c.f52602r);
                }
                sb.append("]");
            } else {
                sb.append(" no content");
            }
            sb.append(C2794j.f5766d);
            return sb.toString();
        }

        Spanned toSpanned() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            CharSequence charSequence = this.text;
            if (charSequence != null) {
                spannableStringBuilder.append(charSequence);
            } else {
                List<TreeNode> list = this.children;
                if (list != null) {
                    for (TreeNode treeNode : list) {
                        if (treeNode == null) {
                            Log.w(SpanFormatter.TAG, "NULL child. Should not happen!!!");
                        } else {
                            spannableStringBuilder.append((CharSequence) treeNode.toSpanned());
                        }
                    }
                }
            }
            if (!(this.cStyle == null && this.pStyle == null)) {
                Object obj = this.cStyle;
                if (obj == null) {
                    obj = this.pStyle;
                }
                spannableStringBuilder.setSpan(obj, 0, spannableStringBuilder.length(), 33);
            }
            return spannableStringBuilder;
        }
    }
}
