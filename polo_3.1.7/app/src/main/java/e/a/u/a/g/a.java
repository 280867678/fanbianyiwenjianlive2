package e.a.u.a.g;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import e.a.o.c;
import e.a.w.m;
import java.io.File;
import java.util.HashMap;

/* compiled from: Mimetypes.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: b  reason: collision with root package name */
    public static final c f7831b = LogFactory.a(a.class);

    /* renamed from: c  reason: collision with root package name */
    public static a f7832c = null;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap<String, String> f7833a = new HashMap<>();

    public a() {
        this.f7833a.put("3gp", "video/3gpp");
        this.f7833a.put("ai", "application/postscript");
        this.f7833a.put("aif", "audio/x-aiff");
        this.f7833a.put("aifc", "audio/x-aiff");
        this.f7833a.put("aiff", "audio/x-aiff");
        this.f7833a.put("asc", "text/plain");
        this.f7833a.put("atom", "application/atom+xml");
        this.f7833a.put("au", "audio/basic");
        this.f7833a.put("avi", "video/x-msvideo");
        this.f7833a.put("bcpio", "application/x-bcpio");
        this.f7833a.put("bin", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f7833a.put("bmp", "image/bmp");
        this.f7833a.put("cdf", "application/x-netcdf");
        this.f7833a.put("cgm", "image/cgm");
        this.f7833a.put(LitePalParser.ATTR_CLASS, COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f7833a.put("cpio", "application/x-cpio");
        this.f7833a.put("cpt", "application/mac-compactpro");
        this.f7833a.put("csh", "application/x-csh");
        this.f7833a.put("css", "text/css");
        this.f7833a.put("dcr", "application/x-director");
        this.f7833a.put("dif", "video/x-dv");
        this.f7833a.put("dir", "application/x-director");
        this.f7833a.put("djv", "image/vnd.djvu");
        this.f7833a.put("djvu", "image/vnd.djvu");
        this.f7833a.put("dll", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f7833a.put("dmg", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f7833a.put("dms", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f7833a.put("doc", "application/msword");
        this.f7833a.put("dtd", "application/xml-dtd");
        this.f7833a.put("dv", "video/x-dv");
        this.f7833a.put("dvi", "application/x-dvi");
        this.f7833a.put("dxr", "application/x-director");
        this.f7833a.put("eps", "application/postscript");
        this.f7833a.put("etx", "text/x-setext");
        this.f7833a.put("exe", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f7833a.put("ez", "application/andrew-inset");
        this.f7833a.put("flv", "video/x-flv");
        this.f7833a.put("gif", "image/gif");
        this.f7833a.put("gram", "application/srgs");
        this.f7833a.put("grxml", "application/srgs+xml");
        this.f7833a.put("gtar", "application/x-gtar");
        this.f7833a.put("gz", "application/x-gzip");
        this.f7833a.put("hdf", "application/x-hdf");
        this.f7833a.put("hqx", "application/mac-binhex40");
        this.f7833a.put("htm", "text/html");
        this.f7833a.put("html", "text/html");
        this.f7833a.put("ice", "x-conference/x-cooltalk");
        this.f7833a.put("ico", "image/x-icon");
        this.f7833a.put("ics", "text/calendar");
        this.f7833a.put("ief", "image/ief");
        this.f7833a.put("ifb", "text/calendar");
        this.f7833a.put("iges", "model/iges");
        this.f7833a.put("igs", "model/iges");
        this.f7833a.put("jnlp", "application/x-java-jnlp-file");
        this.f7833a.put("jp2", "image/jp2");
        this.f7833a.put("jpe", "image/jpeg");
        this.f7833a.put("jpeg", "image/jpeg");
        this.f7833a.put("jpg", "image/jpeg");
        this.f7833a.put("js", "application/x-javascript");
        this.f7833a.put("kar", "audio/midi");
        this.f7833a.put("latex", "application/x-latex");
        this.f7833a.put("lha", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f7833a.put("lzh", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f7833a.put("m3u", "audio/x-mpegurl");
        this.f7833a.put("m4a", "audio/mp4a-latm");
        this.f7833a.put("m4p", "audio/mp4a-latm");
        this.f7833a.put("m4u", "video/vnd.mpegurl");
        this.f7833a.put("m4v", "video/x-m4v");
        this.f7833a.put("mac", "image/x-macpaint");
        this.f7833a.put("man", "application/x-troff-man");
        this.f7833a.put("mathml", "application/mathml+xml");
        this.f7833a.put("me", "application/x-troff-me");
        this.f7833a.put("mesh", "model/mesh");
        this.f7833a.put("mid", "audio/midi");
        this.f7833a.put("midi", "audio/midi");
        this.f7833a.put("mif", "application/vnd.mif");
        this.f7833a.put("mov", "video/quicktime");
        this.f7833a.put("movie", "video/x-sgi-movie");
        this.f7833a.put("mp2", "audio/mpeg");
        this.f7833a.put("mp3", "audio/mpeg");
        this.f7833a.put("mp4", "video/mp4");
        this.f7833a.put("mpe", "video/mpeg");
        this.f7833a.put("mpeg", "video/mpeg");
        this.f7833a.put("mpg", "video/mpeg");
        this.f7833a.put("mpga", "audio/mpeg");
        this.f7833a.put("ms", "application/x-troff-ms");
        this.f7833a.put("msh", "model/mesh");
        this.f7833a.put("mxu", "video/vnd.mpegurl");
        this.f7833a.put("nc", "application/x-netcdf");
        this.f7833a.put("oda", "application/oda");
        this.f7833a.put("ogg", "application/ogg");
        this.f7833a.put("ogv", "video/ogv");
        this.f7833a.put("pbm", "image/x-portable-bitmap");
        this.f7833a.put("pct", "image/pict");
        this.f7833a.put("pdb", "chemical/x-pdb");
        this.f7833a.put("pdf", "application/pdf");
        this.f7833a.put("pgm", "image/x-portable-graymap");
        this.f7833a.put("pgn", "application/x-chess-pgn");
        this.f7833a.put("pic", "image/pict");
        this.f7833a.put("pict", "image/pict");
        this.f7833a.put("png", "image/png");
        this.f7833a.put("pnm", "image/x-portable-anymap");
        this.f7833a.put("pnt", "image/x-macpaint");
        this.f7833a.put("pntg", "image/x-macpaint");
        this.f7833a.put("ppm", "image/x-portable-pixmap");
        this.f7833a.put("ppt", "application/vnd.ms-powerpoint");
        this.f7833a.put("ps", "application/postscript");
        this.f7833a.put("qt", "video/quicktime");
        this.f7833a.put("qti", "image/x-quicktime");
        this.f7833a.put("qtif", "image/x-quicktime");
        this.f7833a.put("ra", "audio/x-pn-realaudio");
        this.f7833a.put("ram", "audio/x-pn-realaudio");
        this.f7833a.put("ras", "image/x-cmu-raster");
        this.f7833a.put("rdf", "application/rdf+xml");
        this.f7833a.put("rgb", "image/x-rgb");
        this.f7833a.put("rm", "application/vnd.rn-realmedia");
        this.f7833a.put("roff", "application/x-troff");
        this.f7833a.put("rtf", "text/rtf");
        this.f7833a.put("rtx", "text/richtext");
        this.f7833a.put("sgm", "text/sgml");
        this.f7833a.put("sgml", "text/sgml");
        this.f7833a.put("sh", "application/x-sh");
        this.f7833a.put("shar", "application/x-shar");
        this.f7833a.put("silo", "model/mesh");
        this.f7833a.put("sit", "application/x-stuffit");
        this.f7833a.put("skd", "application/x-koan");
        this.f7833a.put("skm", "application/x-koan");
        this.f7833a.put("skp", "application/x-koan");
        this.f7833a.put("skt", "application/x-koan");
        this.f7833a.put("smi", "application/smil");
        this.f7833a.put("smil", "application/smil");
        this.f7833a.put("snd", "audio/basic");
        this.f7833a.put("so", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f7833a.put("spl", "application/x-futuresplash");
        this.f7833a.put("src", "application/x-wais-source");
        this.f7833a.put("sv4cpio", "application/x-sv4cpio");
        this.f7833a.put("sv4crc", "application/x-sv4crc");
        this.f7833a.put("svg", "image/svg+xml");
        this.f7833a.put("swf", "application/x-shockwave-flash");
        this.f7833a.put("t", "application/x-troff");
        this.f7833a.put("tar", "application/x-tar");
        this.f7833a.put("tcl", "application/x-tcl");
        this.f7833a.put("tex", "application/x-tex");
        this.f7833a.put("texi", "application/x-texinfo");
        this.f7833a.put("texinfo", "application/x-texinfo");
        this.f7833a.put("tif", "image/tiff");
        this.f7833a.put("tiff", "image/tiff");
        this.f7833a.put("tr", "application/x-troff");
        this.f7833a.put("tsv", "text/tab-separated-values");
        this.f7833a.put("txt", "text/plain");
        this.f7833a.put("ustar", "application/x-ustar");
        this.f7833a.put("vcd", "application/x-cdlink");
        this.f7833a.put("vrml", "model/vrml");
        this.f7833a.put("vxml", "application/voicexml+xml");
        this.f7833a.put("wav", "audio/x-wav");
        this.f7833a.put("wbmp", Downsampler.WBMP_MIME_TYPE);
        this.f7833a.put("wbxml", "application/vnd.wap.wbxml");
        this.f7833a.put("webm", "video/webm");
        this.f7833a.put("wml", "text/vnd.wap.wml");
        this.f7833a.put("wmlc", "application/vnd.wap.wmlc");
        this.f7833a.put("wmls", "text/vnd.wap.wmlscript");
        this.f7833a.put("wmlsc", "application/vnd.wap.wmlscriptc");
        this.f7833a.put("wmv", "video/x-ms-wmv");
        this.f7833a.put("wrl", "model/vrml");
        this.f7833a.put("xbm", "image/x-xbitmap");
        this.f7833a.put("xht", "application/xhtml+xml");
        this.f7833a.put("xhtml", "application/xhtml+xml");
        this.f7833a.put("xls", "application/vnd.ms-excel");
        this.f7833a.put("xml", "application/xml");
        this.f7833a.put("xpm", "image/x-xpixmap");
        this.f7833a.put("xsl", "application/xml");
        this.f7833a.put("xslt", "application/xslt+xml");
        this.f7833a.put("xul", "application/vnd.mozilla.xul+xml");
        this.f7833a.put("xwd", "image/x-xwindowdump");
        this.f7833a.put("xyz", "chemical/x-xyz");
        this.f7833a.put("zip", "application/zip");
    }

    public static synchronized a a() {
        synchronized (a.class) {
            if (f7832c != null) {
                return f7832c;
            }
            f7832c = new a();
            if (f7831b.a()) {
                HashMap<String, String> hashMap = f7832c.f7833a;
                for (String str : hashMap.keySet()) {
                    c cVar = f7831b;
                    cVar.a("Setting mime type for extension '" + str + "' to '" + hashMap.get(str) + "'");
                }
            }
            return f7832c;
        }
    }

    public String a(String str) {
        int i2;
        int lastIndexOf = str.lastIndexOf(InstructionFileId.DOT);
        if (lastIndexOf > 0 && (i2 = lastIndexOf + 1) < str.length()) {
            String a2 = m.a(str.substring(i2));
            if (this.f7833a.containsKey(a2)) {
                String str2 = this.f7833a.get(a2);
                if (f7831b.a()) {
                    c cVar = f7831b;
                    cVar.a("Recognised extension '" + a2 + "', mimetype is: '" + str2 + "'");
                }
                return str2;
            } else if (f7831b.a()) {
                c cVar2 = f7831b;
                cVar2.a("Extension '" + a2 + "' is unrecognized in mime type listing, using default mime type: '" + COSRequestHeaderKey.APPLICATION_OCTET_STREAM + "'");
            }
        } else if (f7831b.a()) {
            c cVar3 = f7831b;
            cVar3.a("File name has no extension, mime type cannot be recognised for: " + str);
        }
        return COSRequestHeaderKey.APPLICATION_OCTET_STREAM;
    }

    public String a(File file) {
        return a(file.getName());
    }
}
