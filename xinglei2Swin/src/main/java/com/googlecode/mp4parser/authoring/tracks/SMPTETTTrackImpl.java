package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.Utf8;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.coremedia.iso.boxes.SubSampleInformationBox$SubSampleEntry;
import com.coremedia.iso.boxes.SubSampleInformationBox.SubSampleEntry.SubsampleEntry;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.util.Iso639;
import com.mp4parser.iso14496.part30.XMLSubtitleSampleEntry;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.namespace.NamespaceContext;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class SMPTETTTrackImpl extends AbstractTrack {
    public static final String SMPTE_TT_NAMESPACE = "http://www.smpte-ra.org/schemas/2052-1/2010/smpte-tt";
    XMLSubtitleSampleEntry XMLSubtitleSampleEntry = new XMLSubtitleSampleEntry();
    boolean containsImages;
    SampleDescriptionBox sampleDescriptionBox = new SampleDescriptionBox();
    private long[] sampleDurations;
    List<Sample> samples = new ArrayList();
    SubSampleInformationBox subSampleInformationBox = new SubSampleInformationBox();
    TrackMetaData trackMetaData = new TrackMetaData();

    public void close() throws IOException {
    }

    public String getHandler() {
        return "subt";
    }

    static long toTime(String str) {
        Matcher matcher = Pattern.compile("([0-9][0-9]):([0-9][0-9]):([0-9][0-9])([\\.:][0-9][0-9]?[0-9]?)?").matcher(str);
        if (matcher.matches()) {
            str = matcher.group(1);
            String group = matcher.group(2);
            String group2 = matcher.group(3);
            String group3 = matcher.group(4);
            if (group3 == null) {
                group3 = ".000";
            }
            group3 = group3.replace(":", ".");
            double parseLong = (double) (((((Long.parseLong(str) * 60) * 60) * 1000) + ((Long.parseLong(group) * 60) * 1000)) + (Long.parseLong(group2) * 1000));
            str = new StringBuilder();
            str.append("0");
            str.append(group3);
            double parseDouble = Double.parseDouble(str.toString()) * 1000.0d;
            Double.isNaN(parseLong);
            return (long) (parseLong + parseDouble);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot match ");
        stringBuilder.append(str);
        stringBuilder.append(" to time expression");
        throw new RuntimeException(stringBuilder.toString());
    }

    public static String getLanguage(Document document) {
        return document.getDocumentElement().getAttribute("xml:lang");
    }

    public static long earliestTimestamp(Document document) {
        XPathFactory newInstance = XPathFactory.newInstance();
        NamespaceContext sMPTETTTrackImpl$TextTrackNamespaceContext = new SMPTETTTrackImpl$TextTrackNamespaceContext(null);
        XPath newXPath = newInstance.newXPath();
        newXPath.setNamespaceContext(sMPTETTTrackImpl$TextTrackNamespaceContext);
        try {
            NodeList nodeList = (NodeList) newXPath.compile("//*[@begin]").evaluate(document, XPathConstants.NODESET);
            long j = 0;
            for (int i = 0; i < nodeList.getLength(); i++) {
                j = Math.min(toTime(nodeList.item(i).getAttributes().getNamedItem("begin").getNodeValue()), j);
            }
            return j;
        } catch (Document document2) {
            throw new RuntimeException(document2);
        }
    }

    public static long latestTimestamp(Document document) {
        String str = TtmlNode.END;
        String str2 = "dur";
        XPathFactory newInstance = XPathFactory.newInstance();
        NamespaceContext sMPTETTTrackImpl$TextTrackNamespaceContext = new SMPTETTTrackImpl$TextTrackNamespaceContext(null);
        XPath newXPath = newInstance.newXPath();
        newXPath.setNamespaceContext(sMPTETTTrackImpl$TextTrackNamespaceContext);
        try {
            NodeList nodeList = (NodeList) newXPath.compile("//*[@begin]").evaluate(document, XPathConstants.NODESET);
            long j = 0;
            for (int i = 0; i < nodeList.getLength(); i++) {
                long toTime;
                Node item = nodeList.item(i);
                String nodeValue = item.getAttributes().getNamedItem("begin").getNodeValue();
                if (item.getAttributes().getNamedItem(str2) != null) {
                    toTime = toTime(nodeValue) + toTime(item.getAttributes().getNamedItem(str2).getNodeValue());
                } else if (item.getAttributes().getNamedItem(str) != null) {
                    toTime = toTime(item.getAttributes().getNamedItem(str).getNodeValue());
                } else {
                    throw new RuntimeException("neither end nor dur attribute is present");
                }
                j = Math.max(toTime, j);
            }
            return j;
        } catch (Document document2) {
            throw new RuntimeException(document2);
        }
    }

    public SMPTETTTrackImpl(File... fileArr) throws IOException, ParserConfigurationException, SAXException, XPathExpressionException {
        File[] fileArr2 = fileArr;
        super(fileArr2[0].getName());
        this.sampleDurations = new long[fileArr2.length];
        DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
        newInstance.setNamespaceAware(true);
        DocumentBuilder newDocumentBuilder = newInstance.newDocumentBuilder();
        AnonymousClass1 anonymousClass1 = null;
        long j = 0;
        int i = 0;
        String str = null;
        while (i < fileArr2.length) {
            int i2;
            final File file = fileArr2[i];
            SubSampleInformationBox$SubSampleEntry subSampleInformationBox$SubSampleEntry = new SubSampleInformationBox$SubSampleEntry();
            r0.subSampleInformationBox.getEntries().add(subSampleInformationBox$SubSampleEntry);
            subSampleInformationBox$SubSampleEntry.setSampleDelta(1);
            Document parse = newDocumentBuilder.parse(file);
            String language = getLanguage(parse);
            if (str == null) {
                str = language;
            } else if (!str.equals(language)) {
                throw new RuntimeException("Within one Track all sample documents need to have the same language");
            }
            XPathFactory newInstance2 = XPathFactory.newInstance();
            NamespaceContext sMPTETTTrackImpl$TextTrackNamespaceContext = new SMPTETTTrackImpl$TextTrackNamespaceContext(anonymousClass1);
            XPath newXPath = newInstance2.newXPath();
            newXPath.setNamespaceContext(sMPTETTTrackImpl$TextTrackNamespaceContext);
            long latestTimestamp = latestTimestamp(parse);
            r0.sampleDurations[i] = latestTimestamp - j;
            NodeList nodeList = (NodeList) newXPath.compile("/ttml:tt/ttml:body/ttml:div/@smpte:backgroundImage").evaluate(parse, XPathConstants.NODESET);
            HashMap hashMap = new HashMap();
            Collection hashSet = new HashSet();
            for (i2 = 0; i2 < nodeList.getLength(); i2++) {
                hashSet.add(nodeList.item(i2).getNodeValue());
            }
            Collection<String> arrayList = new ArrayList(hashSet);
            Collections.sort(arrayList);
            i2 = 1;
            for (String language2 : arrayList) {
                String substring = language2.substring(language2.lastIndexOf("."));
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("urn:dece:container:subtitleimageindex:");
                int i3 = i2 + 1;
                stringBuilder.append(i2);
                stringBuilder.append(substring);
                hashMap.put(language2, stringBuilder.toString());
                i2 = i3;
                fileArr2 = fileArr;
            }
            if (arrayList.isEmpty()) {
                r0.samples.add(new Sample() {
                    public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
                        Channels.newOutputStream(writableByteChannel).write(SMPTETTTrackImpl.this.streamToByteArray(new FileInputStream(file)));
                    }

                    public long getSize() {
                        return file.length();
                    }

                    public ByteBuffer asByteBuffer() {
                        try {
                            return ByteBuffer.wrap(SMPTETTTrackImpl.this.streamToByteArray(new FileInputStream(file)));
                        } catch (Throwable e) {
                            throw new RuntimeException(e);
                        }
                    }
                });
            } else {
                String str2 = new String(streamToByteArray(new FileInputStream(file)));
                for (Entry entry : hashMap.entrySet()) {
                    str2 = str2.replace((CharSequence) entry.getKey(), (CharSequence) entry.getValue());
                }
                final List arrayList2 = new ArrayList();
                r0.samples.add(new Sample() {
                    public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
                        writableByteChannel.write(ByteBuffer.wrap(Utf8.convert(str2)));
                        for (File fileInputStream : arrayList2) {
                            FileInputStream fileInputStream2 = new FileInputStream(fileInputStream);
                            byte[] bArr = new byte[8096];
                            while (true) {
                                int read = fileInputStream2.read(bArr);
                                if (-1 != read) {
                                    writableByteChannel.write(ByteBuffer.wrap(bArr, 0, read));
                                }
                            }
                        }
                    }

                    public long getSize() {
                        long length = (long) Utf8.convert(str2).length;
                        for (File length2 : arrayList2) {
                            length += length2.length();
                        }
                        return length;
                    }

                    public ByteBuffer asByteBuffer() {
                        OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            writeTo(Channels.newChannel(byteArrayOutputStream));
                            return ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
                        } catch (Throwable e) {
                            throw new RuntimeException(e);
                        }
                    }
                });
                SubsampleEntry subsampleEntry = new SubsampleEntry();
                subsampleEntry.setSubsampleSize((long) Utf8.utf8StringLengthInBytes(str2));
                subSampleInformationBox$SubSampleEntry.getSubsampleEntries().add(subsampleEntry);
                for (String file2 : arrayList) {
                    File file3 = new File(file.getParentFile(), file2);
                    arrayList2.add(file3);
                    SubsampleEntry subsampleEntry2 = new SubsampleEntry();
                    subsampleEntry2.setSubsampleSize(file3.length());
                    subSampleInformationBox$SubSampleEntry.getSubsampleEntries().add(subsampleEntry2);
                }
            }
            i++;
            fileArr2 = fileArr;
            j = latestTimestamp;
            anonymousClass1 = null;
        }
        r0.trackMetaData.setLanguage(Iso639.convert2to3(str));
        XMLSubtitleSampleEntry xMLSubtitleSampleEntry = r0.XMLSubtitleSampleEntry;
        String file22 = SMPTE_TT_NAMESPACE;
        xMLSubtitleSampleEntry.setNamespace(file22);
        r0.XMLSubtitleSampleEntry.setSchemaLocation(file22);
        if (r0.containsImages) {
            r0.XMLSubtitleSampleEntry.setAuxiliaryMimeTypes("image/png");
        } else {
            r0.XMLSubtitleSampleEntry.setAuxiliaryMimeTypes("");
        }
        r0.sampleDescriptionBox.addBox(r0.XMLSubtitleSampleEntry);
        r0.trackMetaData.setTimescale(30000);
        r0.trackMetaData.setLayer(65535);
    }

    private byte[] streamToByteArray(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[8096];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 == read) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.sampleDescriptionBox;
    }

    public long[] getSampleDurations() {
        long[] jArr = new long[this.sampleDurations.length];
        for (int i = 0; i < jArr.length; i++) {
            jArr[i] = (this.sampleDurations[i] * this.trackMetaData.getTimescale()) / 1000;
        }
        return jArr;
    }

    public TrackMetaData getTrackMetaData() {
        return this.trackMetaData;
    }

    public List<Sample> getSamples() {
        return this.samples;
    }

    public SubSampleInformationBox getSubsampleInformationBox() {
        return this.subSampleInformationBox;
    }
}
