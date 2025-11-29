package com.amazonaws.services.p092s3.util;

import co.tinode.tinodesdk.Tinode;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.regions.ServiceAbbreviations;
import com.amazonaws.util.StringUtils;
import com.google.android.exoplayer2.util.C6828n;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import com.umeng.socialize.net.utils.C16443b;
import com.umeng.socialize.p418c.C16310c;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.StringTokenizer;
import javax.xml.XMLConstants;
import org.fourthline.cling.support.model.dlna.DLNAProfiles;
import org.seamless.xhtml.XHTML;

/* renamed from: com.amazonaws.services.s3.util.Mimetypes */
/* loaded from: classes2.dex */
public final class Mimetypes {

    /* renamed from: a */
    public static final String f9033a = "application/xml";

    /* renamed from: b */
    public static final String f9034b = "text/html";

    /* renamed from: c */
    public static final String f9035c = "application/octet-stream";

    /* renamed from: d */
    public static final String f9036d = "application/x-gzip";

    /* renamed from: e */
    private static final Log f9037e = LogFactory.m65837a(Mimetypes.class);

    /* renamed from: f */
    private static Mimetypes f9038f = null;

    /* renamed from: g */
    private final HashMap<String, String> f9039g = new HashMap<>();

    Mimetypes() {
        this.f9039g.put("3gp", "video/3gpp");
        this.f9039g.put("ai", "application/postscript");
        this.f9039g.put("aif", "audio/x-aiff");
        this.f9039g.put("aifc", "audio/x-aiff");
        this.f9039g.put("aiff", "audio/x-aiff");
        this.f9039g.put("asc", "text/plain");
        this.f9039g.put("atom", "application/atom+xml");
        this.f9039g.put("au", "audio/basic");
        this.f9039g.put("avi", DLNAProfiles.DLNAMimeTypes.MIME_VIDEO_XMS_AVI);
        this.f9039g.put("bcpio", "application/x-bcpio");
        this.f9039g.put("bin", "application/octet-stream");
        this.f9039g.put("bmp", "image/bmp");
        this.f9039g.put("cdf", "application/x-netcdf");
        this.f9039g.put("cgm", "image/cgm");
        this.f9039g.put(XHTML.ATTR.CLASS, "application/octet-stream");
        this.f9039g.put("cpio", "application/x-cpio");
        this.f9039g.put("cpt", "application/mac-compactpro");
        this.f9039g.put("csh", "application/x-csh");
        this.f9039g.put("css", "text/css");
        this.f9039g.put("dcr", "application/x-director");
        this.f9039g.put("dif", "video/x-dv");
        this.f9039g.put(SharePatchInfo.OAT_DIR, "application/x-director");
        this.f9039g.put("djv", "image/vnd.djvu");
        this.f9039g.put("djvu", "image/vnd.djvu");
        this.f9039g.put("dll", "application/octet-stream");
        this.f9039g.put("dmg", "application/octet-stream");
        this.f9039g.put("dms", "application/octet-stream");
        this.f9039g.put("doc", "application/msword");
        this.f9039g.put("dtd", "application/xml-dtd");
        this.f9039g.put("dv", "video/x-dv");
        this.f9039g.put("dvi", "application/x-dvi");
        this.f9039g.put("dxr", "application/x-director");
        this.f9039g.put("eps", "application/postscript");
        this.f9039g.put("etx", "text/x-setext");
        this.f9039g.put("exe", "application/octet-stream");
        this.f9039g.put("ez", "application/andrew-inset");
        this.f9039g.put("flv", "video/x-flv");
        this.f9039g.put("gif", "image/gif");
        this.f9039g.put("gram", "application/srgs");
        this.f9039g.put("grxml", "application/srgs+xml");
        this.f9039g.put("gtar", "application/x-gtar");
        this.f9039g.put("gz", f9036d);
        this.f9039g.put("hdf", "application/x-hdf");
        this.f9039g.put("hqx", "application/mac-binhex40");
        this.f9039g.put("htm", "text/html");
        this.f9039g.put("html", "text/html");
        this.f9039g.put("ice", "x-conference/x-cooltalk");
        this.f9039g.put("ico", "image/x-icon");
        this.f9039g.put("ics", "text/calendar");
        this.f9039g.put("ief", "image/ief");
        this.f9039g.put("ifb", "text/calendar");
        this.f9039g.put("iges", "model/iges");
        this.f9039g.put("igs", "model/iges");
        this.f9039g.put("jnlp", "application/x-java-jnlp-file");
        this.f9039g.put("jp2", "image/jp2");
        this.f9039g.put("jpe", DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_JPEG);
        this.f9039g.put("jpeg", DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_JPEG);
        this.f9039g.put("jpg", DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_JPEG);
        this.f9039g.put("js", "application/x-javascript");
        this.f9039g.put("kar", "audio/midi");
        this.f9039g.put("latex", "application/x-latex");
        this.f9039g.put("lha", "application/octet-stream");
        this.f9039g.put("lzh", "application/octet-stream");
        this.f9039g.put("m3u", "audio/x-mpegurl");
        this.f9039g.put("m4a", C6828n.f22589r);
        this.f9039g.put("m4p", C6828n.f22589r);
        this.f9039g.put("m4u", "video/vnd.mpegurl");
        this.f9039g.put("m4v", "video/x-m4v");
        this.f9039g.put(C16443b.f51494f, "image/x-macpaint");
        this.f9039g.put("man", "application/x-troff-man");
        this.f9039g.put("mathml", "application/mathml+xml");
        this.f9039g.put(Tinode.TOPIC_ME, "application/x-troff-me");
        this.f9039g.put("mesh", "model/mesh");
        this.f9039g.put("mid", "audio/midi");
        this.f9039g.put("midi", "audio/midi");
        this.f9039g.put("mif", "application/vnd.mif");
        this.f9039g.put("mov", "video/quicktime");
        this.f9039g.put("movie", "video/x-sgi-movie");
        this.f9039g.put("mp2", "audio/mpeg");
        this.f9039g.put("mp3", "audio/mpeg");
        this.f9039g.put("mp4", "video/mp4");
        this.f9039g.put("mpe", "video/mpeg");
        this.f9039g.put("mpeg", "video/mpeg");
        this.f9039g.put("mpg", "video/mpeg");
        this.f9039g.put("mpga", "audio/mpeg");
        this.f9039g.put("ms", "application/x-troff-ms");
        this.f9039g.put("msh", "model/mesh");
        this.f9039g.put("mxu", "video/vnd.mpegurl");
        this.f9039g.put("nc", "application/x-netcdf");
        this.f9039g.put("oda", "application/oda");
        this.f9039g.put("ogg", "application/ogg");
        this.f9039g.put("ogv", "video/ogv");
        this.f9039g.put("pbm", "image/x-portable-bitmap");
        this.f9039g.put("pct", "image/pict");
        this.f9039g.put("pdb", "chemical/x-pdb");
        this.f9039g.put("pdf", "application/pdf");
        this.f9039g.put("pgm", "image/x-portable-graymap");
        this.f9039g.put("pgn", "application/x-chess-pgn");
        this.f9039g.put("pic", "image/pict");
        this.f9039g.put("pict", "image/pict");
        this.f9039g.put("png", DLNAProfiles.DLNAMimeTypes.MIME_IMAGE_PNG);
        this.f9039g.put("pnm", "image/x-portable-anymap");
        this.f9039g.put("pnt", "image/x-macpaint");
        this.f9039g.put("pntg", "image/x-macpaint");
        this.f9039g.put("ppm", "image/x-portable-pixmap");
        this.f9039g.put("ppt", "application/vnd.ms-powerpoint");
        this.f9039g.put("ps", "application/postscript");
        this.f9039g.put("qt", "video/quicktime");
        this.f9039g.put("qti", "image/x-quicktime");
        this.f9039g.put("qtif", "image/x-quicktime");
        this.f9039g.put("ra", "audio/x-pn-realaudio");
        this.f9039g.put("ram", "audio/x-pn-realaudio");
        this.f9039g.put("ras", "image/x-cmu-raster");
        this.f9039g.put("rdf", "application/rdf+xml");
        this.f9039g.put("rgb", "image/x-rgb");
        this.f9039g.put("rm", "application/vnd.rn-realmedia");
        this.f9039g.put("roff", "application/x-troff");
        this.f9039g.put("rtf", "text/rtf");
        this.f9039g.put("rtx", "text/richtext");
        this.f9039g.put("sgm", "text/sgml");
        this.f9039g.put("sgml", "text/sgml");
        this.f9039g.put("sh", "application/x-sh");
        this.f9039g.put("shar", "application/x-shar");
        this.f9039g.put("silo", "model/mesh");
        this.f9039g.put("sit", "application/x-stuffit");
        this.f9039g.put("skd", "application/x-koan");
        this.f9039g.put("skm", "application/x-koan");
        this.f9039g.put("skp", "application/x-koan");
        this.f9039g.put("skt", "application/x-koan");
        this.f9039g.put("smi", "application/smil");
        this.f9039g.put("smil", "application/smil");
        this.f9039g.put("snd", "audio/basic");
        this.f9039g.put("so", "application/octet-stream");
        this.f9039g.put("spl", "application/x-futuresplash");
        this.f9039g.put("src", "application/x-wais-source");
        this.f9039g.put("sv4cpio", "application/x-sv4cpio");
        this.f9039g.put("sv4crc", "application/x-sv4crc");
        this.f9039g.put("svg", "image/svg+xml");
        this.f9039g.put(ServiceAbbreviations.f7778w, "application/x-shockwave-flash");
        this.f9039g.put("t", "application/x-troff");
        this.f9039g.put("tar", "application/x-tar");
        this.f9039g.put("tcl", "application/x-tcl");
        this.f9039g.put("tex", "application/x-tex");
        this.f9039g.put("texi", "application/x-texinfo");
        this.f9039g.put("texinfo", "application/x-texinfo");
        this.f9039g.put("tif", "image/tiff");
        this.f9039g.put("tiff", "image/tiff");
        this.f9039g.put("tr", "application/x-troff");
        this.f9039g.put("tsv", "text/tab-separated-values");
        this.f9039g.put(C16310c.f50906t, "text/plain");
        this.f9039g.put("ustar", "application/x-ustar");
        this.f9039g.put("vcd", "application/x-cdlink");
        this.f9039g.put("vrml", "model/vrml");
        this.f9039g.put("vxml", "application/voicexml+xml");
        this.f9039g.put("wav", "audio/x-wav");
        this.f9039g.put("wbmp", "image/vnd.wap.wbmp");
        this.f9039g.put("wbxml", "application/vnd.wap.wbxml");
        this.f9039g.put("webm", C6828n.f22577f);
        this.f9039g.put("wml", "text/vnd.wap.wml");
        this.f9039g.put("wmlc", "application/vnd.wap.wmlc");
        this.f9039g.put("wmls", "text/vnd.wap.wmlscript");
        this.f9039g.put("wmlsc", "application/vnd.wap.wmlscriptc");
        this.f9039g.put("wmv", DLNAProfiles.DLNAMimeTypes.MIME_VIDEO_WMV);
        this.f9039g.put("wrl", "model/vrml");
        this.f9039g.put("xbm", "image/x-xbitmap");
        this.f9039g.put("xht", "application/xhtml+xml");
        this.f9039g.put("xhtml", "application/xhtml+xml");
        this.f9039g.put("xls", "application/vnd.ms-excel");
        this.f9039g.put(XMLConstants.XML_NS_PREFIX, f9033a);
        this.f9039g.put("xpm", "image/x-xpixmap");
        this.f9039g.put("xsl", f9033a);
        this.f9039g.put("xslt", "application/xslt+xml");
        this.f9039g.put("xul", "application/vnd.mozilla.xul+xml");
        this.f9039g.put("xwd", "image/x-xwindowdump");
        this.f9039g.put("xyz", "chemical/x-xyz");
        this.f9039g.put("zip", "application/zip");
    }

    /* renamed from: a */
    public static synchronized Mimetypes m62157a() {
        synchronized (Mimetypes.class) {
            if (f9038f != null) {
                return f9038f;
            }
            f9038f = new Mimetypes();
            if (f9037e.mo65855a()) {
                HashMap<String, String> hashMap = f9038f.f9039g;
                for (String str : hashMap.keySet()) {
                    Log log = f9037e;
                    log.mo65850b("Setting mime type for extension '" + str + "' to '" + hashMap.get(str) + "'");
                }
            }
            return f9038f;
        }
    }

    /* renamed from: a */
    public void m62155a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StringUtils.f9201a));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                String trim = readLine.trim();
                if (trim.startsWith("#") || trim.length() == 0) {
                    f9037e.mo65850b("Ignoring comments and empty lines.");
                } else {
                    StringTokenizer stringTokenizer = new StringTokenizer(trim, " \t");
                    if (stringTokenizer.countTokens() > 1) {
                        String nextToken = stringTokenizer.nextToken();
                        while (stringTokenizer.hasMoreTokens()) {
                            String nextToken2 = stringTokenizer.nextToken();
                            this.f9039g.put(StringUtils.m61888d(nextToken2), nextToken);
                            if (f9037e.mo65855a()) {
                                Log log = f9037e;
                                log.mo65850b("Setting mime type for extension '" + StringUtils.m61888d(nextToken2) + "' to '" + nextToken + "'");
                            }
                        }
                    } else if (f9037e.mo65855a()) {
                        Log log2 = f9037e;
                        log2.mo65850b("Ignoring mimetype with no associated file extensions: '" + trim + "'");
                    }
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public String m62154a(String str) {
        int i;
        int lastIndexOf = str.lastIndexOf(".");
        if (lastIndexOf > 0 && (i = lastIndexOf + 1) < str.length()) {
            String d = StringUtils.m61888d(str.substring(i));
            if (this.f9039g.containsKey(d)) {
                String str2 = this.f9039g.get(d);
                if (f9037e.mo65855a()) {
                    Log log = f9037e;
                    log.mo65850b("Recognised extension '" + d + "', mimetype is: '" + str2 + "'");
                }
                return str2;
            } else if (f9037e.mo65855a()) {
                Log log2 = f9037e;
                log2.mo65850b("Extension '" + d + "' is unrecognized in mime type listing, using default mime type: 'application/octet-stream'");
            }
        } else if (f9037e.mo65855a()) {
            Log log3 = f9037e;
            log3.mo65850b("File name has no extension, mime type cannot be recognised for: " + str);
        }
        return "application/octet-stream";
    }

    /* renamed from: a */
    public String m62156a(File file) {
        return m62154a(file.getName());
    }

    /* renamed from: a */
    public void m62153a(String str, String str2) {
        this.f9039g.put(StringUtils.m61888d(str), str2);
    }
}
