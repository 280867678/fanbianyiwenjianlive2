package p067e.p068a.p089u.p090a.p095g;

import com.amazonaws.logging.LogFactory;
import com.amazonaws.services.p010s3.model.InstructionFileId;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import java.io.File;
import java.util.HashMap;
import p067e.p068a.p075o.Log;
import p067e.p068a.p097w.StringUtils;

/* renamed from: e.a.u.a.g.a */
/* loaded from: classes.dex */
public final class Mimetypes {

    /* renamed from: b */
    public static final Log f12073b = LogFactory.m21444a(Mimetypes.class);

    /* renamed from: c */
    public static Mimetypes f12074c = null;

    /* renamed from: a */
    public final HashMap<String, String> f12075a = new HashMap<>();

    public Mimetypes() {
        this.f12075a.put("3gp", "video/3gpp");
        this.f12075a.put("ai", "application/postscript");
        this.f12075a.put("aif", "audio/x-aiff");
        this.f12075a.put("aifc", "audio/x-aiff");
        this.f12075a.put("aiff", "audio/x-aiff");
        this.f12075a.put("asc", "text/plain");
        this.f12075a.put("atom", "application/atom+xml");
        this.f12075a.put("au", "audio/basic");
        this.f12075a.put("avi", "video/x-msvideo");
        this.f12075a.put("bcpio", "application/x-bcpio");
        this.f12075a.put("bin", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f12075a.put("bmp", "image/bmp");
        this.f12075a.put("cdf", "application/x-netcdf");
        this.f12075a.put("cgm", "image/cgm");
        this.f12075a.put(LitePalParser.ATTR_CLASS, COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f12075a.put("cpio", "application/x-cpio");
        this.f12075a.put("cpt", "application/mac-compactpro");
        this.f12075a.put("csh", "application/x-csh");
        this.f12075a.put("css", "text/css");
        this.f12075a.put("dcr", "application/x-director");
        this.f12075a.put("dif", "video/x-dv");
        this.f12075a.put("dir", "application/x-director");
        this.f12075a.put("djv", "image/vnd.djvu");
        this.f12075a.put("djvu", "image/vnd.djvu");
        this.f12075a.put("dll", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f12075a.put("dmg", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f12075a.put("dms", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f12075a.put("doc", "application/msword");
        this.f12075a.put("dtd", "application/xml-dtd");
        this.f12075a.put("dv", "video/x-dv");
        this.f12075a.put("dvi", "application/x-dvi");
        this.f12075a.put("dxr", "application/x-director");
        this.f12075a.put("eps", "application/postscript");
        this.f12075a.put("etx", "text/x-setext");
        this.f12075a.put("exe", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f12075a.put("ez", "application/andrew-inset");
        this.f12075a.put("flv", "video/x-flv");
        this.f12075a.put("gif", "image/gif");
        this.f12075a.put("gram", "application/srgs");
        this.f12075a.put("grxml", "application/srgs+xml");
        this.f12075a.put("gtar", "application/x-gtar");
        this.f12075a.put("gz", "application/x-gzip");
        this.f12075a.put("hdf", "application/x-hdf");
        this.f12075a.put("hqx", "application/mac-binhex40");
        this.f12075a.put("htm", "text/html");
        this.f12075a.put("html", "text/html");
        this.f12075a.put("ice", "x-conference/x-cooltalk");
        this.f12075a.put("ico", "image/x-icon");
        this.f12075a.put("ics", "text/calendar");
        this.f12075a.put("ief", "image/ief");
        this.f12075a.put("ifb", "text/calendar");
        this.f12075a.put("iges", "model/iges");
        this.f12075a.put("igs", "model/iges");
        this.f12075a.put("jnlp", "application/x-java-jnlp-file");
        this.f12075a.put("jp2", "image/jp2");
        this.f12075a.put("jpe", "image/jpeg");
        this.f12075a.put("jpeg", "image/jpeg");
        this.f12075a.put("jpg", "image/jpeg");
        this.f12075a.put("js", "application/x-javascript");
        this.f12075a.put("kar", "audio/midi");
        this.f12075a.put("latex", "application/x-latex");
        this.f12075a.put("lha", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f12075a.put("lzh", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f12075a.put("m3u", "audio/x-mpegurl");
        this.f12075a.put("m4a", "audio/mp4a-latm");
        this.f12075a.put("m4p", "audio/mp4a-latm");
        this.f12075a.put("m4u", "video/vnd.mpegurl");
        this.f12075a.put("m4v", "video/x-m4v");
        this.f12075a.put("mac", "image/x-macpaint");
        this.f12075a.put("man", "application/x-troff-man");
        this.f12075a.put("mathml", "application/mathml+xml");
        this.f12075a.put("me", "application/x-troff-me");
        this.f12075a.put("mesh", "model/mesh");
        this.f12075a.put("mid", "audio/midi");
        this.f12075a.put("midi", "audio/midi");
        this.f12075a.put("mif", "application/vnd.mif");
        this.f12075a.put("mov", "video/quicktime");
        this.f12075a.put("movie", "video/x-sgi-movie");
        this.f12075a.put("mp2", "audio/mpeg");
        this.f12075a.put("mp3", "audio/mpeg");
        this.f12075a.put("mp4", "video/mp4");
        this.f12075a.put("mpe", "video/mpeg");
        this.f12075a.put("mpeg", "video/mpeg");
        this.f12075a.put("mpg", "video/mpeg");
        this.f12075a.put("mpga", "audio/mpeg");
        this.f12075a.put("ms", "application/x-troff-ms");
        this.f12075a.put("msh", "model/mesh");
        this.f12075a.put("mxu", "video/vnd.mpegurl");
        this.f12075a.put("nc", "application/x-netcdf");
        this.f12075a.put("oda", "application/oda");
        this.f12075a.put("ogg", "application/ogg");
        this.f12075a.put("ogv", "video/ogv");
        this.f12075a.put("pbm", "image/x-portable-bitmap");
        this.f12075a.put("pct", "image/pict");
        this.f12075a.put("pdb", "chemical/x-pdb");
        this.f12075a.put("pdf", "application/pdf");
        this.f12075a.put("pgm", "image/x-portable-graymap");
        this.f12075a.put("pgn", "application/x-chess-pgn");
        this.f12075a.put("pic", "image/pict");
        this.f12075a.put("pict", "image/pict");
        this.f12075a.put("png", "image/png");
        this.f12075a.put("pnm", "image/x-portable-anymap");
        this.f12075a.put("pnt", "image/x-macpaint");
        this.f12075a.put("pntg", "image/x-macpaint");
        this.f12075a.put("ppm", "image/x-portable-pixmap");
        this.f12075a.put("ppt", "application/vnd.ms-powerpoint");
        this.f12075a.put("ps", "application/postscript");
        this.f12075a.put("qt", "video/quicktime");
        this.f12075a.put("qti", "image/x-quicktime");
        this.f12075a.put("qtif", "image/x-quicktime");
        this.f12075a.put("ra", "audio/x-pn-realaudio");
        this.f12075a.put("ram", "audio/x-pn-realaudio");
        this.f12075a.put("ras", "image/x-cmu-raster");
        this.f12075a.put("rdf", "application/rdf+xml");
        this.f12075a.put("rgb", "image/x-rgb");
        this.f12075a.put("rm", "application/vnd.rn-realmedia");
        this.f12075a.put("roff", "application/x-troff");
        this.f12075a.put("rtf", "text/rtf");
        this.f12075a.put("rtx", "text/richtext");
        this.f12075a.put("sgm", "text/sgml");
        this.f12075a.put("sgml", "text/sgml");
        this.f12075a.put("sh", "application/x-sh");
        this.f12075a.put("shar", "application/x-shar");
        this.f12075a.put("silo", "model/mesh");
        this.f12075a.put("sit", "application/x-stuffit");
        this.f12075a.put("skd", "application/x-koan");
        this.f12075a.put("skm", "application/x-koan");
        this.f12075a.put("skp", "application/x-koan");
        this.f12075a.put("skt", "application/x-koan");
        this.f12075a.put("smi", "application/smil");
        this.f12075a.put("smil", "application/smil");
        this.f12075a.put("snd", "audio/basic");
        this.f12075a.put("so", COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
        this.f12075a.put("spl", "application/x-futuresplash");
        this.f12075a.put("src", "application/x-wais-source");
        this.f12075a.put("sv4cpio", "application/x-sv4cpio");
        this.f12075a.put("sv4crc", "application/x-sv4crc");
        this.f12075a.put("svg", "image/svg+xml");
        this.f12075a.put("swf", "application/x-shockwave-flash");
        this.f12075a.put("t", "application/x-troff");
        this.f12075a.put("tar", "application/x-tar");
        this.f12075a.put("tcl", "application/x-tcl");
        this.f12075a.put("tex", "application/x-tex");
        this.f12075a.put("texi", "application/x-texinfo");
        this.f12075a.put("texinfo", "application/x-texinfo");
        this.f12075a.put("tif", "image/tiff");
        this.f12075a.put("tiff", "image/tiff");
        this.f12075a.put("tr", "application/x-troff");
        this.f12075a.put("tsv", "text/tab-separated-values");
        this.f12075a.put("txt", "text/plain");
        this.f12075a.put("ustar", "application/x-ustar");
        this.f12075a.put("vcd", "application/x-cdlink");
        this.f12075a.put("vrml", "model/vrml");
        this.f12075a.put("vxml", "application/voicexml+xml");
        this.f12075a.put("wav", "audio/x-wav");
        this.f12075a.put("wbmp", Downsampler.WBMP_MIME_TYPE);
        this.f12075a.put("wbxml", "application/vnd.wap.wbxml");
        this.f12075a.put("webm", "video/webm");
        this.f12075a.put("wml", "text/vnd.wap.wml");
        this.f12075a.put("wmlc", "application/vnd.wap.wmlc");
        this.f12075a.put("wmls", "text/vnd.wap.wmlscript");
        this.f12075a.put("wmlsc", "application/vnd.wap.wmlscriptc");
        this.f12075a.put("wmv", "video/x-ms-wmv");
        this.f12075a.put("wrl", "model/vrml");
        this.f12075a.put("xbm", "image/x-xbitmap");
        this.f12075a.put("xht", "application/xhtml+xml");
        this.f12075a.put("xhtml", "application/xhtml+xml");
        this.f12075a.put("xls", "application/vnd.ms-excel");
        this.f12075a.put("xml", "application/xml");
        this.f12075a.put("xpm", "image/x-xpixmap");
        this.f12075a.put("xsl", "application/xml");
        this.f12075a.put("xslt", "application/xslt+xml");
        this.f12075a.put("xul", "application/vnd.mozilla.xul+xml");
        this.f12075a.put("xwd", "image/x-xwindowdump");
        this.f12075a.put("xyz", "chemical/x-xyz");
        this.f12075a.put("zip", "application/zip");
    }

    /* renamed from: a */
    public static synchronized Mimetypes m10527a() {
        synchronized (Mimetypes.class) {
            if (f12074c != null) {
                return f12074c;
            }
            f12074c = new Mimetypes();
            if (f12073b.mo10793a()) {
                HashMap<String, String> hashMap = f12074c.f12075a;
                for (String str : hashMap.keySet()) {
                    Log cVar = f12073b;
                    cVar.mo10792a("Setting mime type for extension '" + str + "' to '" + hashMap.get(str) + "'");
                }
            }
            return f12074c;
        }
    }

    /* renamed from: a */
    public String m10525a(String str) {
        int i;
        int lastIndexOf = str.lastIndexOf(InstructionFileId.DOT);
        if (lastIndexOf > 0 && (i = lastIndexOf + 1) < str.length()) {
            String a = StringUtils.m10466a(str.substring(i));
            if (this.f12075a.containsKey(a)) {
                String str2 = this.f12075a.get(a);
                if (f12073b.mo10793a()) {
                    Log cVar = f12073b;
                    cVar.mo10792a("Recognised extension '" + a + "', mimetype is: '" + str2 + "'");
                }
                return str2;
            } else if (f12073b.mo10793a()) {
                Log cVar2 = f12073b;
                cVar2.mo10792a("Extension '" + a + "' is unrecognized in mime type listing, using default mime type: '" + COSRequestHeaderKey.APPLICATION_OCTET_STREAM + "'");
            }
        } else if (f12073b.mo10793a()) {
            Log cVar3 = f12073b;
            cVar3.mo10792a("File name has no extension, mime type cannot be recognised for: " + str);
        }
        return COSRequestHeaderKey.APPLICATION_OCTET_STREAM;
    }

    /* renamed from: a */
    public String m10526a(File file) {
        return m10525a(file.getName());
    }
}
