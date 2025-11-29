package co.tinode.tinodesdk.model;

import com.alipay.sdk.util.C2794j;
import com.amazonaws.services.p092s3.internal.Constants;
import com.fasterxml.jackson.annotation.AbstractC4752n;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.Serializable;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class Drafty implements Serializable {
    public static final String JSON_MIME_TYPE = "application/json";
    private static final int MAX_FORM_ELEMENTS = 8;
    public static final String MIME_TYPE = "text/x-drafty";
    private static final String TAG = "Drafty";
    private Integer Type;
    public Entity[] ent;
    private String fastId;
    public Style[] fmt;
    private String orderId;
    private Sender sender;
    public String txt;
    private String workOrderId;
    private static final String[] INLINE_STYLE_NAME = {"ST", "EM", "DL", "CO"};
    private static final Pattern[] INLINE_STYLE_RE = {Pattern.compile("(?<=^|\\W)\\*([^\\s*]+)\\*(?=$|\\W)"), Pattern.compile("(?<=^|[\\W_])_([^\\s_]+)_(?=$|[\\W_])"), Pattern.compile("(?<=^|\\W)~([^\\s~]+)~(?=$|\\W)"), Pattern.compile("(?<=^|\\W)`([^`]+)`(?=$|\\W)")};
    private static final String[] ENTITY_NAME = {"LN", "MN", "HT"};
    private static final EntityProc[] ENTITY_PROC = {new EntityProc("LN", Pattern.compile("(?<=^|\\W)(https?:\\/\\/)?(?:www\\.)?[-a-zA-Z0-9@:%._\\+~#=]{2,256}\\.[a-z]{2,4}\\b(?:[-a-zA-Z0-9@:%_\\+.~#?&\\/=]*)")) { // from class: co.tinode.tinodesdk.model.Drafty.1
        @Override // co.tinode.tinodesdk.model.Drafty.EntityProc
        Map<String, Object> pack(Matcher matcher) {
            String str;
            HashMap hashMap = new HashMap();
            if (matcher.group(1) == null) {
                str = "http://" + matcher.group();
            } else {
                str = matcher.group();
            }
            hashMap.put("url", str);
            return hashMap;
        }
    }, new EntityProc("MN", Pattern.compile("\\B@(\\w\\w+)")) { // from class: co.tinode.tinodesdk.model.Drafty.2
        @Override // co.tinode.tinodesdk.model.Drafty.EntityProc
        Map<String, Object> pack(Matcher matcher) {
            HashMap hashMap = new HashMap();
            hashMap.put("val", matcher.group());
            return hashMap;
        }
    }, new EntityProc("HT", Pattern.compile("(?<=[\\s,.!]|^)#(\\w\\w+)")) { // from class: co.tinode.tinodesdk.model.Drafty.3
        @Override // co.tinode.tinodesdk.model.Drafty.EntityProc
        Map<String, Object> pack(Matcher matcher) {
            HashMap hashMap = new HashMap();
            hashMap.put("val", matcher.group());
            return hashMap;
        }
    }};

    /* loaded from: classes2.dex */
    public enum DraftyType {
        SENT_TEXT,
        SENT_IMAGE,
        SENT_IMAGE_SOURCE,
        SENT_REPLY_TEXT,
        SENT_REPLY_IMAGE,
        SENT_REPLY_IMAGE_SOURCE,
        RECV_TEXT,
        RECV_IMAGE,
        RECV_IMAGE_SOURCE,
        RECV_REPLY_TEXT,
        RECV_REPLY_IMAGE,
        RECV_REPLY_IMAGE_SOURCE
    }

    /* loaded from: classes3.dex */
    public interface Formatter<T> {
        T apply(String str, Map<String, Object> map, Object obj);
    }

    public Integer getType() {
        return this.Type;
    }

    public void setType(Integer num) {
        this.Type = num;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public String getWorkOrderId() {
        return this.workOrderId;
    }

    public void setWorkOrderId(String str) {
        this.workOrderId = str;
    }

    public String getFastId() {
        return this.fastId;
    }

    public void setFastId(String str) {
        this.fastId = str;
    }

    public Sender getSender() {
        return this.sender;
    }

    public void setSender(Sender sender) {
        this.sender = sender;
    }

    public Drafty() {
        this.Type = 1;
    }

    public Drafty(String str) {
        this.Type = 1;
        Drafty parse = parse(str);
        this.txt = parse.txt;
        this.fmt = parse.fmt;
        this.ent = parse.ent;
    }

    protected Drafty(String str, Style[] styleArr, Entity[] entityArr) {
        this.Type = 1;
        this.orderId = this.orderId;
        this.txt = str;
        this.fmt = styleArr;
        this.ent = entityArr;
    }

    private static List<Span> spannify(String str, Pattern pattern, String str2) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            Span span = new Span();
            span.start = matcher.start(0);
            span.end = matcher.end(1);
            span.text = matcher.group(1);
            span.type = str2;
            arrayList.add(span);
        }
        return arrayList;
    }

    private static List<Span> chunkify(String str, int i, int i2, List<Span> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Span span : list) {
            if (span.start > i) {
                arrayList.add(new Span(str.substring(i, span.start)));
            }
            Span span2 = new Span();
            span2.type = span.type;
            List<Span> chunkify = chunkify(str, span.start + 1, span.end - 1, span.children);
            if (chunkify != null) {
                span2.children = chunkify;
            } else {
                span2.text = span.text;
            }
            arrayList.add(span2);
            i = span.end + 1;
        }
        if (i < i2) {
            arrayList.add(new Span(str.substring(i, i2)));
        }
        return arrayList;
    }

    private static List<Span> toTree(List<Span> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList<Span> arrayList = new ArrayList();
        Span span = list.get(0);
        arrayList.add(span);
        for (int i = 1; i < list.size(); i++) {
            Span span2 = list.get(i);
            if (span2.start > span.end) {
                arrayList.add(span2);
                span = span2;
            } else if (span2.end < span.end) {
                if (span.children == null) {
                    span.children = new ArrayList();
                }
                span.children.add(span2);
            }
        }
        for (Span span3 : arrayList) {
            span3.children = toTree(span3.children);
        }
        return arrayList;
    }

    private static Block draftify(List<Span> list, int i) {
        Block draftify;
        if (list == null) {
            return null;
        }
        Block block = new Block("");
        ArrayList arrayList = new ArrayList();
        for (Span span : list) {
            if (span.text == null && (draftify = draftify(span.children, block.txt.length() + i)) != null) {
                span.text = draftify.txt;
                if (draftify.fmt != null) {
                    arrayList.addAll(draftify.fmt);
                }
            }
            if (span.type != null) {
                arrayList.add(new Style(span.type, block.txt.length() + i, span.text.length()));
            }
            if (span.text != null) {
                block.txt += span.text;
            }
        }
        if (arrayList.size() > 0) {
            block.fmt = arrayList;
        }
        return block;
    }

    private static List<ExtractedEnt> extractEntities(String str) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ENTITY_NAME.length; i++) {
            Matcher matcher = ENTITY_PROC[i].f3959re.matcher(str);
            while (matcher.find()) {
                ExtractedEnt extractedEnt = new ExtractedEnt();
                extractedEnt.f3960at = matcher.start(0);
                extractedEnt.value = matcher.group(0);
                extractedEnt.len = extractedEnt.value.length();
                extractedEnt.f3961tp = ENTITY_NAME[i];
                extractedEnt.data = ENTITY_PROC[i].pack(matcher);
                arrayList.add(extractedEnt);
            }
        }
        return arrayList;
    }

    public static Drafty parseOrder(String str, int i, String str2) {
        Drafty parse = parse(str2);
        parse.setOrderId(str);
        parse.setType(Integer.valueOf(i));
        return parse;
    }

    public static Drafty parseFast(String str) {
        return parse(str);
    }

    public static Drafty parseChat(int i, String str) {
        Drafty parse = parse(str);
        parse.setType(Integer.valueOf(i));
        return parse;
    }

    public static Drafty parseChat(String str) {
        return parseChat(1, str);
    }

    public static Drafty parseWorkOrder(String str, int i, String str2) {
        Drafty parse = parse(str2);
        parse.setWorkOrderId(str);
        parse.setType(Integer.valueOf(i));
        return parse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Drafty parse(String str) {
        Block block;
        List list;
        String[] split = str.split("\\r?\\n");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List arrayList3 = new ArrayList();
        HashMap hashMap = new HashMap();
        int length = split.length;
        List list2 = arrayList3;
        int i = 0;
        while (i < length) {
            String str2 = split[i];
            list2.clear();
            int i2 = 0;
            while (true) {
                String[] strArr = INLINE_STYLE_NAME;
                if (i2 >= strArr.length) {
                    break;
                }
                list2.addAll(spannify(str2, INLINE_STYLE_RE[i2], strArr[i2]));
                i2++;
            }
            if (!list2.isEmpty()) {
                Collections.sort(list2);
                List chunkify = chunkify(str2, 0, str2.length(), toTree(list2));
                block = draftify(chunkify, 0);
                list = chunkify;
            } else {
                block = new Block(str2);
                list = list2;
            }
            for (ExtractedEnt extractedEnt : extractEntities(block.txt)) {
                Integer num = (Integer) hashMap.get(extractedEnt.value);
                if (num == null) {
                    num = Integer.valueOf(arrayList2.size());
                    hashMap.put(extractedEnt.value, num);
                    arrayList2.add(new Entity(extractedEnt.f3961tp, extractedEnt.data));
                }
                block.addStyle(new Style(extractedEnt.f3960at, extractedEnt.len, num.intValue()));
            }
            arrayList.add(block);
            i++;
            list2 = list;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList4 = new ArrayList();
        if (arrayList.size() > 0) {
            Block block2 = (Block) arrayList.get(0);
            if (block2.txt != null) {
                sb.append(block2.txt);
            }
            if (block2.fmt != null) {
                arrayList4.addAll(block2.fmt);
            }
            for (int i3 = 1; i3 < arrayList.size(); i3++) {
                int length2 = sb.length() + 1;
                arrayList4.add(new Style("BR", length2 - 1, 1));
                Block block3 = (Block) arrayList.get(i3);
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(block3.txt);
                if (block3.fmt != null) {
                    for (Style style : block3.fmt) {
                        style.f3962at += length2;
                        arrayList4.add(style);
                    }
                }
            }
        }
        String sb2 = sb.toString();
        Entity[] entityArr = null;
        Style[] styleArr = arrayList4.size() > 0 ? (Style[]) arrayList4.toArray(new Style[0]) : null;
        if (arrayList2.size() > 0) {
            entityArr = (Entity[]) arrayList2.toArray(new Entity[0]);
        }
        return new Drafty(sb2, styleArr, entityArr);
    }

    @AbstractC4752n
    public Style[] getStyles() {
        return this.fmt;
    }

    @AbstractC4752n
    public Entity[] getEntities() {
        return this.ent;
    }

    @AbstractC4752n
    public String[] getEntReferences() {
        Entity[] entityArr;
        Object obj;
        if (this.ent == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Entity entity : this.ent) {
            if (!(entity == null || entity.data == null || (obj = entity.data.get("ref")) == null)) {
                arrayList.add((String) obj);
            }
        }
        if (arrayList.size() > 0) {
            return (String[]) arrayList.toArray(new String[0]);
        }
        return null;
    }

    @AbstractC4752n
    public Entity getEntity(Style style) {
        Entity[] entityArr = this.ent;
        if (entityArr == null) {
            return null;
        }
        try {
            return entityArr[style.key == null ? 0 : style.key.intValue()];
        } catch (ArrayIndexOutOfBoundsException unused) {
            return null;
        }
    }

    public String toString() {
        String str = this.txt;
        return str != null ? str : "";
    }

    private void prepareForEntity(int i, int i2) {
        Style[] styleArr = this.fmt;
        if (styleArr == null) {
            this.fmt = new Style[1];
        } else {
            this.fmt = (Style[]) Arrays.copyOf(styleArr, styleArr.length + 1);
        }
        Entity[] entityArr = this.ent;
        if (entityArr == null) {
            this.ent = new Entity[1];
        } else {
            this.ent = (Entity[]) Arrays.copyOf(entityArr, entityArr.length + 1);
        }
        Style[] styleArr2 = this.fmt;
        styleArr2[styleArr2.length - 1] = new Style(i, i2, this.ent.length - 1);
    }

    public Drafty insertImage(int i, String str, byte[] bArr, int i2, int i3, String str2) {
        return insertImage(i, str, bArr, i2, i3, str2, null, 0L);
    }

    public Drafty insertImage(int i, String str, byte[] bArr, int i2, int i3, String str2, URL url, long j) {
        if (bArr == null && url == null) {
            throw new IllegalArgumentException("Either image bits or reference URL must not be null.");
        }
        String str3 = this.txt;
        if (str3 == null || str3.length() < i + 1 || i < 0) {
            throw new IndexOutOfBoundsException("Invalid insertion position");
        }
        prepareForEntity(i, 1);
        HashMap hashMap = new HashMap();
        if (str != null && !str.equals("")) {
            hashMap.put("mime", str);
        }
        if (bArr != null) {
            hashMap.put("val", bArr);
        }
        hashMap.put("width", Integer.valueOf(i2));
        hashMap.put("height", Integer.valueOf(i3));
        if (str2 != null && !str2.equals("")) {
            hashMap.put("name", str2);
        }
        if (url != null) {
            hashMap.put("ref", url.toString());
        }
        if (j > 0) {
            hashMap.put("size", Long.valueOf(j));
        }
        Entity[] entityArr = this.ent;
        entityArr[entityArr.length - 1] = new Entity("IM", hashMap);
        return this;
    }

    public Drafty attachFile(String str, byte[] bArr, String str2, String str3, long j, int i, int i2) {
        if (bArr == null && str3 == null) {
            throw new IllegalArgumentException("Either file bits or reference URL must not be null.");
        }
        prepareForEntity(-1, 1);
        HashMap hashMap = new HashMap();
        if (str != null && !str.equals("")) {
            hashMap.put("mime", str);
        }
        if (bArr != null) {
            hashMap.put("val", bArr);
        }
        if (str2 != null && !str2.equals("")) {
            hashMap.put("name", str2);
        }
        if (str3 != null) {
            hashMap.put("ref", str3);
        }
        hashMap.put("width", Integer.valueOf(i));
        hashMap.put("height", Integer.valueOf(i2));
        if (j > 0) {
            hashMap.put("size", Long.valueOf(j));
        }
        Entity[] entityArr = this.ent;
        entityArr[entityArr.length - 1] = new Entity("IM", hashMap);
        return this;
    }

    public Drafty attachJSON(Map<String, Object> map) {
        prepareForEntity(-1, 1);
        HashMap hashMap = new HashMap();
        hashMap.put("mime", "application/json");
        hashMap.put("val", map);
        Entity[] entityArr = this.ent;
        entityArr[entityArr.length - 1] = new Entity("EX", hashMap);
        return this;
    }

    public Drafty attachEnt(Map<String, Object> map) {
        if (map == null) {
            return this;
        }
        prepareForEntity(-1, 1);
        Entity[] entityArr = this.ent;
        entityArr[entityArr.length - 1] = new Entity("RP", map);
        return this;
    }

    protected Drafty insertButton(int i, int i2, String str, String str2, String str3, String str4) {
        prepareForEntity(i, i2);
        if (!"url".equals(str2) && !"pub".equals(str2)) {
            throw new IllegalArgumentException("Unknown action type " + str2);
        } else if (!"url".equals(str2) || str4 != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("act", str2);
            if (str != null && !str.equals("")) {
                hashMap.put("name", str);
            }
            if (str3 != null && !str3.equals("")) {
                hashMap.put("val", str3);
            }
            if ("url".equals(str2)) {
                hashMap.put("ref", str4);
            }
            Entity[] entityArr = this.ent;
            entityArr[entityArr.length - 1] = new Entity("BN", hashMap);
            return this;
        } else {
            throw new IllegalArgumentException("URL required for URL buttons");
        }
    }

    @AbstractC4752n
    public boolean isPlain() {
        return this.ent == null && this.fmt == null;
    }

    private <T> List<T> forEach(String str, int i, int i2, List<Span> list, Formatter<T> formatter) {
        LinkedList linkedList = new LinkedList();
        if (list == null) {
            linkedList.add(formatter.apply(null, null, str.substring(i, i2)));
            return linkedList;
        }
        ListIterator<Span> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            Span next = listIterator.next();
            if (next.start >= 0 || !next.type.equals("EX")) {
                if (i < next.start) {
                    linkedList.add(formatter.apply(null, null, str.substring(i, next.start)));
                    i = next.start;
                }
                int i3 = i;
                LinkedList linkedList2 = new LinkedList();
                while (true) {
                    if (!listIterator.hasNext()) {
                        break;
                    }
                    Span next2 = listIterator.next();
                    if (next2.start >= next.end) {
                        listIterator.previous();
                        break;
                    }
                    linkedList2.add(next2);
                }
                LinkedList linkedList3 = linkedList2.size() == 0 ? null : linkedList2;
                if (next.type.equals("BN")) {
                    next.data = next.data != null ? next.data : new HashMap<>();
                    String substring = str.substring(next.start, next.end);
                    next.data.put("title", substring);
                    linkedList.add(formatter.apply(next.type, next.data, substring));
                } else {
                    linkedList.add(formatter.apply(next.type, next.data, forEach(str, i3, next.end, linkedList3, formatter)));
                }
                i = next.end;
            } else {
                linkedList.add(formatter.apply(next.type, next.data, null));
            }
        }
        if (i < i2) {
            linkedList.add(formatter.apply(null, null, str.substring(i, i2)));
        }
        return linkedList;
    }

    public <T> T format(Formatter<T> formatter) {
        Style[] styleArr;
        if (this.txt == null) {
            this.txt = "";
        }
        Style[] styleArr2 = this.fmt;
        if (styleArr2 == null || styleArr2.length == 0) {
            Entity[] entityArr = this.ent;
            if (entityArr == null || entityArr.length != 1) {
                return formatter.apply(null, null, this.txt);
            }
            this.fmt = new Style[1];
            this.fmt[0] = new Style(0, 0, 0);
        }
        ArrayList arrayList = new ArrayList();
        for (Style style : this.fmt) {
            if (style.len < 0) {
                style.len = 0;
            }
            if (style.f3962at < -1) {
                style.f3962at = -1;
            }
            if (style.f3963tp == null || "".equals(style.f3963tp)) {
                arrayList.add(new Span(style.f3962at, style.f3962at + style.len, style.key != null ? style.key.intValue() : 0));
            } else {
                arrayList.add(new Span(style.f3963tp, style.f3962at, style.f3962at + style.len));
            }
        }
        Collections.sort(arrayList, new Comparator<Span>() { // from class: co.tinode.tinodesdk.model.Drafty.4
            public int compare(Span span, Span span2) {
                if (span.start - span2.start == 0) {
                    return span2.end - span.end;
                }
                return span.start - span2.start;
            }
        });
        for (Span span : arrayList) {
            if (this.ent != null && ((span.type == null || "".equals(span.type)) && span.key >= 0)) {
                int i = span.key;
                Entity[] entityArr2 = this.ent;
                if (i < entityArr2.length && entityArr2[span.key] != null) {
                    span.type = this.ent[span.key].f3958tp;
                    span.data = this.ent[span.key].data;
                }
            }
            if (span.type == null || "".equals(span.type)) {
                span.type = "HD";
            }
        }
        String str = this.txt;
        return formatter.apply(null, null, forEach(str, 0, str.length(), arrayList, formatter));
    }

    private String toPlainText() {
        return "{txt: '" + this.txt + "',fmt: " + Arrays.toString(this.fmt) + ",ent: " + Arrays.toString(this.ent) + C2794j.f5766d;
    }

    /* loaded from: classes2.dex */
    public static class Style implements Serializable, Comparable<Style> {

        /* renamed from: at */
        public int f3962at;
        public Integer key;
        public int len;

        /* renamed from: tp */
        public String f3963tp;

        public Style() {
        }

        public Style(String str, int i, int i2) {
            this.f3962at = i;
            this.len = i2;
            this.f3963tp = str;
            this.key = null;
        }

        public Style(int i, int i2, int i3) {
            this.f3963tp = null;
            this.f3962at = i;
            this.len = i2;
            this.key = Integer.valueOf(i3);
        }

        public int compareTo(Style style) {
            int i = this.f3962at;
            int i2 = style.f3962at;
            return i == i2 ? style.len - this.len : i - i2;
        }

        @AbstractC4752n
        public String getType() {
            return this.f3963tp;
        }

        @AbstractC4752n
        public int getOffset() {
            return this.f3962at;
        }

        @AbstractC4752n
        public int length() {
            return this.len;
        }

        public String toString() {
            return "{tp: '" + this.f3963tp + "', at: " + this.f3962at + ", len: " + this.len + ", key: " + this.key + C2794j.f5766d;
        }
    }

    /* loaded from: classes2.dex */
    public static class Entity implements Serializable {
        public Map<String, Object> data;

        /* renamed from: tp */
        public String f3958tp;

        public Entity() {
        }

        public Entity(String str, Map<String, Object> map) {
            this.f3958tp = str;
            this.data = map;
        }

        @AbstractC4752n
        public String getType() {
            return this.f3958tp;
        }

        public Map<String, Object> getData() {
            return this.data;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("{tp: '");
            sb.append(this.f3958tp);
            sb.append("', data: ");
            Map<String, Object> map = this.data;
            sb.append(map != null ? map.toString() : Constants.f8361n);
            sb.append(C2794j.f5766d);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class Block {
        List<Style> fmt;
        String txt;

        public Block() {
        }

        Block(String str) {
            this.txt = str;
        }

        void addStyle(Style style) {
            if (this.fmt == null) {
                this.fmt = new ArrayList();
            }
            this.fmt.add(style);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class Span implements Comparable<Span> {
        List<Span> children;
        Map<String, Object> data;
        int end;
        int key;
        int start;
        String text;
        String type;

        Span() {
        }

        Span(String str) {
            this.text = str;
        }

        Span(String str, int i, int i2) {
            this.type = str;
            this.start = i;
            this.end = i2;
        }

        Span(int i, int i2, int i3) {
            this.type = null;
            this.start = i;
            this.end = i2;
            this.key = i3;
        }

        public int compareTo(Span span) {
            return this.start - span.start;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("{start=");
            sb.append(this.start);
            sb.append(",end=");
            sb.append(this.end);
            sb.append(",type=");
            sb.append(this.type);
            sb.append(",data=");
            Map<String, Object> map = this.data;
            sb.append(map != null ? map.toString() : Constants.f8361n);
            sb.append(C2794j.f5766d);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class ExtractedEnt {

        /* renamed from: at */
        int f3960at;
        Map<String, Object> data;
        int len;

        /* renamed from: tp */
        String f3961tp;
        String value;

        private ExtractedEnt() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static abstract class EntityProc {
        String name;

        /* renamed from: re */
        Pattern f3959re;

        abstract Map<String, Object> pack(Matcher matcher);

        EntityProc(String str, Pattern pattern) {
            this.name = str;
            this.f3959re = pattern;
        }
    }
}
