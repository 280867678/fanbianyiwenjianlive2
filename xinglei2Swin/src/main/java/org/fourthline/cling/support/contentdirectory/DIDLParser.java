package org.fourthline.cling.support.contentdirectory;

import com.seven.movie.common.utils.IOUtils;
import java.io.InputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.net.URI;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.fourthline.cling.binding.xml.Descriptor.Device;
import org.fourthline.cling.model.XMLUtil;
import org.fourthline.cling.support.model.DIDLContent;
import org.fourthline.cling.support.model.DIDLObject;
import org.fourthline.cling.support.model.DIDLObject.Class;
import org.fourthline.cling.support.model.DIDLObject.Property;
import org.fourthline.cling.support.model.DIDLObject.Property.DC;
import org.fourthline.cling.support.model.DIDLObject.Property.SEC;
import org.fourthline.cling.support.model.DIDLObject.Property.UPNP.NAMESPACE;
import org.fourthline.cling.support.model.DescMeta;
import org.fourthline.cling.support.model.ProtocolInfo;
import org.fourthline.cling.support.model.Res;
import org.fourthline.cling.support.model.container.Container;
import org.fourthline.cling.support.model.item.Item;
import org.seamless.util.Exceptions;
import org.seamless.util.io.IO;
import org.seamless.xml.SAXParser;
import org.seamless.xml.SAXParser.Handler;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

public class DIDLParser extends SAXParser {
    public static final String UNKNOWN_TITLE = "Unknown Title";
    private static final Logger log = Logger.getLogger(DIDLParser.class.getName());

    public abstract class DIDLObjectHandler<I extends DIDLObject> extends Handler<I> {
        protected DIDLObjectHandler(I i, Handler handler) {
            super(i, handler);
        }

        public void endElement(java.lang.String r6, java.lang.String r7, java.lang.String r8) throws org.xml.sax.SAXException {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r5 = this;
            super.endElement(r6, r7, r8);
            r8 = "http://purl.org/dc/elements/1.1/";
            r8 = r8.equals(r6);
            if (r8 == 0) goto L_0x010b;
        L_0x000b:
            r6 = "title";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0022;
        L_0x0013:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = r5.getCharacters();
            r6.setTitle(r7);
            goto L_0x0563;
        L_0x0022:
            r6 = "creator";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0039;
        L_0x002a:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = r5.getCharacters();
            r6.setCreator(r7);
            goto L_0x0563;
        L_0x0039:
            r6 = "description";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0055;
        L_0x0041:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$DC$DESCRIPTION;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x0055:
            r6 = "publisher";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0076;
        L_0x005d:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$DC$PUBLISHER;
            r8 = new org.fourthline.cling.support.model.Person;
            r0 = r5.getCharacters();
            r8.<init>(r0);
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x0076:
            r6 = "contributor";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0097;
        L_0x007e:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$DC$CONTRIBUTOR;
            r8 = new org.fourthline.cling.support.model.Person;
            r0 = r5.getCharacters();
            r8.<init>(r0);
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x0097:
            r6 = "date";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x00b3;
        L_0x009f:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$DC$DATE;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x00b3:
            r6 = "language";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x00cf;
        L_0x00bb:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$DC$LANGUAGE;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x00cf:
            r6 = "rights";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x00eb;
        L_0x00d7:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$DC$RIGHTS;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x00eb:
            r6 = "relation";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0563;
        L_0x00f3:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$DC$RELATION;
            r8 = r5.getCharacters();
            r8 = java.net.URI.create(r8);
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x010b:
            r8 = "urn:schemas-upnp-org:metadata-1-0/upnp/";
            r6 = r8.equals(r6);
            if (r6 == 0) goto L_0x0563;
        L_0x0113:
            r6 = "writeStatus";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x014c;
        L_0x011b:
            r6 = r5.getInstance();	 Catch:{ Exception -> 0x012e }
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;	 Catch:{ Exception -> 0x012e }
            r7 = r5.getCharacters();	 Catch:{ Exception -> 0x012e }
            r7 = org.fourthline.cling.support.model.WriteStatus.valueOf(r7);	 Catch:{ Exception -> 0x012e }
            r6.setWriteStatus(r7);	 Catch:{ Exception -> 0x012e }
            goto L_0x0563;
        L_0x012e:
            r6 = org.fourthline.cling.support.contentdirectory.DIDLParser.log;
            r7 = new java.lang.StringBuilder;
            r7.<init>();
            r8 = "Ignoring invalid writeStatus value: ";
            r7.append(r8);
            r8 = r5.getCharacters();
            r7.append(r8);
            r7 = r7.toString();
            r6.info(r7);
            goto L_0x0563;
        L_0x014c:
            r6 = "class";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0172;
        L_0x0154:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Class;
            r8 = r5.getCharacters();
            r0 = r5.getAttributes();
            r1 = "name";
            r0 = r0.getValue(r1);
            r7.<init>(r8, r0);
            r6.setClazz(r7);
            goto L_0x0563;
        L_0x0172:
            r6 = "artist";
            r6 = r6.equals(r7);
            r8 = "role";
            if (r6 == 0) goto L_0x019d;
        L_0x017c:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$ARTIST;
            r0 = new org.fourthline.cling.support.model.PersonWithRole;
            r1 = r5.getCharacters();
            r2 = r5.getAttributes();
            r8 = r2.getValue(r8);
            r0.<init>(r1, r8);
            r7.<init>(r0);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x019d:
            r6 = "actor";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x01c6;
        L_0x01a5:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$ACTOR;
            r0 = new org.fourthline.cling.support.model.PersonWithRole;
            r1 = r5.getCharacters();
            r2 = r5.getAttributes();
            r8 = r2.getValue(r8);
            r0.<init>(r1, r8);
            r7.<init>(r0);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x01c6:
            r6 = "author";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x01ef;
        L_0x01ce:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$AUTHOR;
            r0 = new org.fourthline.cling.support.model.PersonWithRole;
            r1 = r5.getCharacters();
            r2 = r5.getAttributes();
            r8 = r2.getValue(r8);
            r0.<init>(r1, r8);
            r7.<init>(r0);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x01ef:
            r6 = "producer";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0210;
        L_0x01f7:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$PRODUCER;
            r8 = new org.fourthline.cling.support.model.Person;
            r0 = r5.getCharacters();
            r8.<init>(r0);
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x0210:
            r6 = "director";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0231;
        L_0x0218:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$DIRECTOR;
            r8 = new org.fourthline.cling.support.model.Person;
            r0 = r5.getCharacters();
            r8.<init>(r0);
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x0231:
            r6 = "longDescription";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x024d;
        L_0x0239:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$LONG_DESCRIPTION;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x024d:
            r6 = "storageUsed";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x026d;
        L_0x0255:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$STORAGE_USED;
            r8 = r5.getCharacters();
            r8 = java.lang.Long.valueOf(r8);
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x026d:
            r6 = "storageTotal";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x028d;
        L_0x0275:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$STORAGE_TOTAL;
            r8 = r5.getCharacters();
            r8 = java.lang.Long.valueOf(r8);
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x028d:
            r6 = "storageFree";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x02ad;
        L_0x0295:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$STORAGE_FREE;
            r8 = r5.getCharacters();
            r8 = java.lang.Long.valueOf(r8);
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x02ad:
            r6 = "storageMaxPartition";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x02cd;
        L_0x02b5:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$STORAGE_MAX_PARTITION;
            r8 = r5.getCharacters();
            r8 = java.lang.Long.valueOf(r8);
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x02cd:
            r6 = "storageMedium";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x02ed;
        L_0x02d5:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$STORAGE_MEDIUM;
            r8 = r5.getCharacters();
            r8 = org.fourthline.cling.support.model.StorageMedium.valueOrVendorSpecificOf(r8);
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x02ed:
            r6 = "genre";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0309;
        L_0x02f5:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$GENRE;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x0309:
            r6 = "album";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0325;
        L_0x0311:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$ALBUM;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x0325:
            r6 = "playlist";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0341;
        L_0x032d:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$PLAYLIST;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x0341:
            r6 = "region";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x035d;
        L_0x0349:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$REGION;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x035d:
            r6 = "rating";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0379;
        L_0x0365:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$RATING;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x0379:
            r6 = "toc";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0395;
        L_0x0381:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$TOC;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x0395:
            r6 = "albumArtURI";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x03e4;
        L_0x039d:
            r6 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$ALBUM_ART_URI;
            r7 = r5.getCharacters();
            r7 = java.net.URI.create(r7);
            r6.<init>(r7);
            r7 = r5.getAttributes();
            r8 = 0;
        L_0x03af:
            r0 = r7.getLength();
            if (r8 >= r0) goto L_0x03d9;
        L_0x03b5:
            r0 = r7.getLocalName(r8);
            r1 = "profileID";
            r0 = r1.equals(r0);
            if (r0 == 0) goto L_0x03d6;
        L_0x03c1:
            r0 = new org.fourthline.cling.support.model.DIDLObject$Property$DLNA$PROFILE_ID;
            r1 = new org.fourthline.cling.support.model.DIDLAttribute;
            r2 = r7.getValue(r8);
            r3 = "urn:schemas-dlna-org:metadata-1-0/";
            r4 = "dlna";
            r1.<init>(r3, r4, r2);
            r0.<init>(r1);
            r6.addAttribute(r0);
        L_0x03d6:
            r8 = r8 + 1;
            goto L_0x03af;
        L_0x03d9:
            r7 = r5.getInstance();
            r7 = (org.fourthline.cling.support.model.DIDLObject) r7;
            r7.addProperty(r6);
            goto L_0x0563;
        L_0x03e4:
            r6 = "artistDiscographyURI";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0404;
        L_0x03ec:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$ARTIST_DISCO_URI;
            r8 = r5.getCharacters();
            r8 = java.net.URI.create(r8);
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x0404:
            r6 = "lyricsURI";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0424;
        L_0x040c:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$LYRICS_URI;
            r8 = r5.getCharacters();
            r8 = java.net.URI.create(r8);
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x0424:
            r6 = "icon";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0444;
        L_0x042c:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$ICON;
            r8 = r5.getCharacters();
            r8 = java.net.URI.create(r8);
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x0444:
            r6 = "radioCallSign";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0460;
        L_0x044c:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$RADIO_CALL_SIGN;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x0460:
            r6 = "radioStationID";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x047c;
        L_0x0468:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$RADIO_STATION_ID;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x047c:
            r6 = "radioBand";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0498;
        L_0x0484:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$RADIO_BAND;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x0498:
            r6 = "channelNr";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x04b8;
        L_0x04a0:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$CHANNEL_NR;
            r8 = r5.getCharacters();
            r8 = java.lang.Integer.valueOf(r8);
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x04b8:
            r6 = "channelName";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x04d4;
        L_0x04c0:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$CHANNEL_NAME;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x04d4:
            r6 = "scheduledStartTime";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x04f0;
        L_0x04dc:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$SCHEDULED_START_TIME;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x04f0:
            r6 = "scheduledEndTime";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x050b;
        L_0x04f8:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$SCHEDULED_END_TIME;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x050b:
            r6 = "DVDRegionCode";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x052a;
        L_0x0513:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$DVD_REGION_CODE;
            r8 = r5.getCharacters();
            r8 = java.lang.Integer.valueOf(r8);
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x052a:
            r6 = "originalTrackNumber";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0549;
        L_0x0532:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$ORIGINAL_TRACK_NUMBER;
            r8 = r5.getCharacters();
            r8 = java.lang.Integer.valueOf(r8);
            r7.<init>(r8);
            r6.addProperty(r7);
            goto L_0x0563;
        L_0x0549:
            r6 = "userAnnotation";
            r6 = r6.equals(r7);
            if (r6 == 0) goto L_0x0563;
        L_0x0551:
            r6 = r5.getInstance();
            r6 = (org.fourthline.cling.support.model.DIDLObject) r6;
            r7 = new org.fourthline.cling.support.model.DIDLObject$Property$UPNP$USER_ANNOTATION;
            r8 = r5.getCharacters();
            r7.<init>(r8);
            r6.addProperty(r7);
        L_0x0563:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.contentdirectory.DIDLParser.DIDLObjectHandler.endElement(java.lang.String, java.lang.String, java.lang.String):void");
        }
    }

    public class ContainerHandler extends DIDLObjectHandler<Container> {
        public ContainerHandler(Container container, Handler handler) {
            super(container, handler);
        }

        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            super.startElement(str, str2, str3, attributes);
            if (DIDLContent.NAMESPACE_URI.equals(str) != null) {
                if (str2.equals("item") != null) {
                    str = DIDLParser.this.createItem(attributes);
                    ((Container) getInstance()).addItem(str);
                    DIDLParser.this.createItemHandler(str, this);
                } else if (str2.equals("desc") != null) {
                    str = DIDLParser.this.createDescMeta(attributes);
                    ((Container) getInstance()).addDescMetadata(str);
                    DIDLParser.this.createDescMetaHandler(str, this);
                } else if (str2.equals("res") != null) {
                    str = DIDLParser.this.createResource(attributes);
                    if (str != null) {
                        ((Container) getInstance()).addResource(str);
                        DIDLParser.this.createResHandler(str, this);
                    }
                }
            }
        }

        public void endElement(String str, String str2, String str3) throws SAXException {
            super.endElement(str, str2, str3);
            if (NAMESPACE.URI.equals(str) != null) {
                str3 = "includeDerived";
                String str4 = "true";
                String str5 = "name";
                if ("searchClass".equals(str2) != null) {
                    ((Container) getInstance()).getSearchClasses().add(new Class(getCharacters(), getAttributes().getValue(str5), str4.equals(getAttributes().getValue(str3))));
                } else if ("createClass".equals(str2) != null) {
                    ((Container) getInstance()).getCreateClasses().add(new Class(getCharacters(), getAttributes().getValue(str5), str4.equals(getAttributes().getValue(str3))));
                }
            }
        }

        protected boolean isLastElement(String str, String str2, String str3) {
            if (DIDLContent.NAMESPACE_URI.equals(str) == null || "container".equals(str2) == null) {
                return null;
            }
            if (((Container) getInstance()).getTitle() == null) {
                str = DIDLParser.log;
                str2 = new StringBuilder();
                str2.append("In DIDL content, missing 'dc:title' element for container: ");
                str2.append(((Container) getInstance()).getId());
                str.warning(str2.toString());
            }
            if (((Container) getInstance()).getClazz() == null) {
                str = DIDLParser.log;
                str2 = new StringBuilder();
                str2.append("In DIDL content, missing 'upnp:class' element for container: ");
                str2.append(((Container) getInstance()).getId());
                str.warning(str2.toString());
            }
            return true;
        }
    }

    public class DescMetaHandler extends Handler<DescMeta> {
        protected Element current = ((Document) getInstance().getMetadata()).getDocumentElement();

        public DescMetaHandler(DescMeta descMeta, Handler handler) {
            super(descMeta, handler);
            descMeta.setMetadata(descMeta.createMetadataDocument());
        }

        public DescMeta<Document> getInstance() {
            return (DescMeta) super.getInstance();
        }

        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            super.startElement(str, str2, str3, attributes);
            str = ((Document) getInstance().getMetadata()).createElementNS(str, str3);
            for (str2 = null; str2 < attributes.getLength(); str2++) {
                str.setAttributeNS(attributes.getURI(str2), attributes.getQName(str2), attributes.getValue(str2));
            }
            this.current.appendChild(str);
            this.current = str;
        }

        public void endElement(String str, String str2, String str3) throws SAXException {
            super.endElement(str, str2, str3);
            if (isLastElement(str, str2, str3) == null) {
                if (getCharacters().length() > null && getCharacters().matches("[\\t\\n\\x0B\\f\\r\\s]+") == null) {
                    this.current.appendChild(((Document) getInstance().getMetadata()).createTextNode(getCharacters()));
                }
                this.current = (Element) this.current.getParentNode();
                this.characters = new StringBuilder();
                this.attributes = null;
            }
        }

        protected boolean isLastElement(String str, String str2, String str3) {
            return (DIDLContent.NAMESPACE_URI.equals(str) == null || "desc".equals(str2) == null) ? null : true;
        }
    }

    public class ItemHandler extends DIDLObjectHandler<Item> {
        public ItemHandler(Item item, Handler handler) {
            super(item, handler);
        }

        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            super.startElement(str, str2, str3, attributes);
            if (DIDLContent.NAMESPACE_URI.equals(str) != null) {
                if (str2.equals("res") != null) {
                    str = DIDLParser.this.createResource(attributes);
                    if (str != null) {
                        ((Item) getInstance()).addResource(str);
                        DIDLParser.this.createResHandler(str, this);
                    }
                } else if (str2.equals("desc") != null) {
                    str = DIDLParser.this.createDescMeta(attributes);
                    ((Item) getInstance()).addDescMetadata(str);
                    DIDLParser.this.createDescMetaHandler(str, this);
                }
            }
        }

        protected boolean isLastElement(String str, String str2, String str3) {
            if (DIDLContent.NAMESPACE_URI.equals(str) == null || "item".equals(str2) == null) {
                return null;
            }
            if (((Item) getInstance()).getTitle() == null) {
                str = DIDLParser.log;
                str2 = new StringBuilder();
                str2.append("In DIDL content, missing 'dc:title' element for item: ");
                str2.append(((Item) getInstance()).getId());
                str.warning(str2.toString());
            }
            if (((Item) getInstance()).getClazz() == null) {
                str = DIDLParser.log;
                str2 = new StringBuilder();
                str2.append("In DIDL content, missing 'upnp:class' element for item: ");
                str2.append(((Item) getInstance()).getId());
                str.warning(str2.toString());
            }
            return true;
        }
    }

    protected class ResHandler extends Handler<Res> {
        public ResHandler(Res res, Handler handler) {
            super(res, handler);
        }

        public void endElement(String str, String str2, String str3) throws SAXException {
            super.endElement(str, str2, str3);
            ((Res) getInstance()).setValue(getCharacters());
        }

        protected boolean isLastElement(String str, String str2, String str3) {
            return (DIDLContent.NAMESPACE_URI.equals(str) == null || "res".equals(str2) == null) ? null : true;
        }
    }

    public class RootHandler extends Handler<DIDLContent> {
        RootHandler(DIDLContent dIDLContent, SAXParser sAXParser) {
            super(dIDLContent, sAXParser);
        }

        public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
            super.startElement(str, str2, str3, attributes);
            if (DIDLContent.NAMESPACE_URI.equals(str) != null) {
                if (str2.equals("container") != null) {
                    str = DIDLParser.this.createContainer(attributes);
                    ((DIDLContent) getInstance()).addContainer(str);
                    DIDLParser.this.createContainerHandler(str, this);
                } else if (str2.equals("item") != null) {
                    str = DIDLParser.this.createItem(attributes);
                    ((DIDLContent) getInstance()).addItem(str);
                    DIDLParser.this.createItemHandler(str, this);
                } else if (str2.equals("desc") != null) {
                    str = DIDLParser.this.createDescMeta(attributes);
                    ((DIDLContent) getInstance()).addDescMetadata(str);
                    DIDLParser.this.createDescMetaHandler(str, this);
                }
            }
        }

        protected boolean isLastElement(String str, String str2, String str3) {
            if (DIDLContent.NAMESPACE_URI.equals(str) == null || "DIDL-Lite".equals(str2) == null) {
                return null;
            }
            ((DIDLContent) getInstance()).replaceGenericContainerAndItems();
            return true;
        }
    }

    protected String booleanToInt(boolean z) {
        return z ? "1" : "0";
    }

    protected org.fourthline.cling.support.model.item.Item createItem(org.xml.sax.Attributes r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.fourthline.cling.support.contentdirectory.DIDLParser.createItem(org.xml.sax.Attributes):org.fourthline.cling.support.model.item.Item
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = new org.fourthline.cling.support.model.item.Item;
        r0.<init>();
        r1 = "id";
        r1 = r4.getValue(r1);
        r0.setId(r1);
        r1 = "parentID";
        r1 = r4.getValue(r1);
        r0.setParentID(r1);
        r1 = org.fourthline.cling.model.types.Datatype.Builtin.BOOLEAN;
        r1 = r1.getDatatype();
        r2 = "restricted";
        r2 = r4.getValue(r2);
        r1 = r1.valueOf(r2);
        r1 = (java.lang.Boolean) r1;
        if (r1 == 0) goto L_0x0034;
        r1 = r1.booleanValue();
        r0.setRestricted(r1);
        goto L_0x0034;
        r1 = "refID";
        r2 = r4.getValue(r1);
        if (r2 == 0) goto L_0x0043;
        r4 = r4.getValue(r1);
        r0.setRefID(r4);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.contentdirectory.DIDLParser.createItem(org.xml.sax.Attributes):org.fourthline.cling.support.model.item.Item");
    }

    public DIDLContent parseResource(String str) throws Exception {
        InputStream inputStream = null;
        try {
            inputStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(str);
            str = parse(IO.readLines(inputStream));
            return str;
        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }

    public DIDLContent parse(String str) throws Exception {
        if (str == null || str.length() == 0) {
            throw new RuntimeException("Null or empty XML");
        }
        DIDLContent dIDLContent = new DIDLContent();
        createRootHandler(dIDLContent, this);
        log.fine("Parsing DIDL XML content");
        parse(new InputSource(new StringReader(str)));
        return dIDLContent;
    }

    protected RootHandler createRootHandler(DIDLContent dIDLContent, SAXParser sAXParser) {
        return new RootHandler(dIDLContent, sAXParser);
    }

    protected ContainerHandler createContainerHandler(Container container, Handler handler) {
        return new ContainerHandler(container, handler);
    }

    protected ItemHandler createItemHandler(Item item, Handler handler) {
        return new ItemHandler(item, handler);
    }

    protected ResHandler createResHandler(Res res, Handler handler) {
        return new ResHandler(res, handler);
    }

    protected DescMetaHandler createDescMetaHandler(DescMeta descMeta, Handler handler) {
        return new DescMetaHandler(descMeta, handler);
    }

    protected org.fourthline.cling.support.model.container.Container createContainer(org.xml.sax.Attributes r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = new org.fourthline.cling.support.model.container.Container;
        r0.<init>();
        r1 = "id";
        r1 = r4.getValue(r1);
        r0.setId(r1);
        r1 = "parentID";
        r1 = r4.getValue(r1);
        r0.setParentID(r1);
        r1 = "childCount";
        r2 = r4.getValue(r1);
        if (r2 == 0) goto L_0x002a;
    L_0x001f:
        r1 = r4.getValue(r1);
        r1 = java.lang.Integer.valueOf(r1);
        r0.setChildCount(r1);
    L_0x002a:
        r1 = org.fourthline.cling.model.types.Datatype.Builtin.BOOLEAN;	 Catch:{ Exception -> 0x0060 }
        r1 = r1.getDatatype();	 Catch:{ Exception -> 0x0060 }
        r2 = "restricted";	 Catch:{ Exception -> 0x0060 }
        r2 = r4.getValue(r2);	 Catch:{ Exception -> 0x0060 }
        r1 = r1.valueOf(r2);	 Catch:{ Exception -> 0x0060 }
        r1 = (java.lang.Boolean) r1;	 Catch:{ Exception -> 0x0060 }
        if (r1 == 0) goto L_0x0045;	 Catch:{ Exception -> 0x0060 }
    L_0x003e:
        r1 = r1.booleanValue();	 Catch:{ Exception -> 0x0060 }
        r0.setRestricted(r1);	 Catch:{ Exception -> 0x0060 }
    L_0x0045:
        r1 = org.fourthline.cling.model.types.Datatype.Builtin.BOOLEAN;	 Catch:{ Exception -> 0x0060 }
        r1 = r1.getDatatype();	 Catch:{ Exception -> 0x0060 }
        r2 = "searchable";	 Catch:{ Exception -> 0x0060 }
        r4 = r4.getValue(r2);	 Catch:{ Exception -> 0x0060 }
        r4 = r1.valueOf(r4);	 Catch:{ Exception -> 0x0060 }
        r4 = (java.lang.Boolean) r4;	 Catch:{ Exception -> 0x0060 }
        if (r4 == 0) goto L_0x0060;	 Catch:{ Exception -> 0x0060 }
    L_0x0059:
        r4 = r4.booleanValue();	 Catch:{ Exception -> 0x0060 }
        r0.setSearchable(r4);	 Catch:{ Exception -> 0x0060 }
    L_0x0060:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.contentdirectory.DIDLParser.createContainer(org.xml.sax.Attributes):org.fourthline.cling.support.model.container.Container");
    }

    protected Res createResource(Attributes attributes) {
        Res res = new Res();
        String str = "importUri";
        if (attributes.getValue(str) != null) {
            res.setImportUri(URI.create(attributes.getValue(str)));
        }
        try {
            res.setProtocolInfo(new ProtocolInfo(attributes.getValue("protocolInfo")));
            str = "size";
            if (attributes.getValue(str) != null) {
                res.setSize(toLongOrNull(attributes.getValue(str)));
            }
            str = "duration";
            if (attributes.getValue(str) != null) {
                res.setDuration(attributes.getValue(str));
            }
            str = "bitrate";
            if (attributes.getValue(str) != null) {
                res.setBitrate(toLongOrNull(attributes.getValue(str)));
            }
            str = "sampleFrequency";
            if (attributes.getValue(str) != null) {
                res.setSampleFrequency(toLongOrNull(attributes.getValue(str)));
            }
            str = "bitsPerSample";
            if (attributes.getValue(str) != null) {
                res.setBitsPerSample(toLongOrNull(attributes.getValue(str)));
            }
            str = "nrAudioChannels";
            if (attributes.getValue(str) != null) {
                res.setNrAudioChannels(toLongOrNull(attributes.getValue(str)));
            }
            str = "colorDepth";
            if (attributes.getValue(str) != null) {
                res.setColorDepth(toLongOrNull(attributes.getValue(str)));
            }
            str = "protection";
            if (attributes.getValue(str) != null) {
                res.setProtection(attributes.getValue(str));
            }
            str = "resolution";
            if (attributes.getValue(str) != null) {
                res.setResolution(attributes.getValue(str));
            }
            return res;
        } catch (Attributes attributes2) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("In DIDL content, invalid resource protocol info: ");
            stringBuilder.append(Exceptions.unwrap(attributes2));
            logger.warning(stringBuilder.toString());
            return null;
        }
    }

    private java.lang.Long toLongOrNull(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = java.lang.Long.valueOf(r1);	 Catch:{ NumberFormatException -> 0x0005 }
        return r1;
    L_0x0005:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.contentdirectory.DIDLParser.toLongOrNull(java.lang.String):java.lang.Long");
    }

    protected DescMeta createDescMeta(Attributes attributes) {
        DescMeta descMeta = new DescMeta();
        descMeta.setId(attributes.getValue("id"));
        String str = "type";
        if (attributes.getValue(str) != null) {
            descMeta.setType(attributes.getValue(str));
        }
        str = "nameSpace";
        if (attributes.getValue(str) != null) {
            descMeta.setNameSpace(URI.create(attributes.getValue(str)));
        }
        return descMeta;
    }

    public String generate(DIDLContent dIDLContent) throws Exception {
        return generate(dIDLContent, false);
    }

    public String generate(DIDLContent dIDLContent, boolean z) throws Exception {
        return documentToString(buildDOM(dIDLContent, z), true);
    }

    protected String documentToString(Document document, boolean z) throws Exception {
        Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
        if (z) {
            newTransformer.setOutputProperty("omit-xml-declaration", "yes");
        }
        z = new StringWriter();
        newTransformer.transform(new DOMSource(document), new StreamResult(z));
        return z.toString();
    }

    protected Document buildDOM(DIDLContent dIDLContent, boolean z) throws Exception {
        DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
        newInstance.setNamespaceAware(true);
        Document newDocument = newInstance.newDocumentBuilder().newDocument();
        generateRoot(dIDLContent, newDocument, z);
        return newDocument;
    }

    protected void generateRoot(DIDLContent dIDLContent, Document document, boolean z) {
        Element createElementNS = document.createElementNS(DIDLContent.NAMESPACE_URI, "DIDL-Lite");
        document.appendChild(createElementNS);
        String str = "http://www.w3.org/2000/xmlns/";
        createElementNS.setAttributeNS(str, "xmlns:upnp", NAMESPACE.URI);
        createElementNS.setAttributeNS(str, "xmlns:dc", DC.NAMESPACE.URI);
        createElementNS.setAttributeNS(str, "xmlns:sec", SEC.NAMESPACE.URI);
        for (Container container : dIDLContent.getContainers()) {
            if (container != null) {
                generateContainer(container, document, createElementNS, z);
            }
        }
        for (Item item : dIDLContent.getItems()) {
            if (item != null) {
                generateItem(item, document, createElementNS);
            }
        }
        for (DescMeta descMeta : dIDLContent.getDescMetadata()) {
            if (descMeta != null) {
                generateDescMetadata(descMeta, document, createElementNS);
            }
        }
    }

    protected void generateContainer(Container container, Document document, Element element, boolean z) {
        if (container.getClazz() != null) {
            element = XMLUtil.appendNewElement(document, element, "container");
            if (container.getId() != null) {
                element.setAttribute("id", container.getId());
                if (container.getParentID() != null) {
                    element.setAttribute("parentID", container.getParentID());
                    if (container.getChildCount() != null) {
                        element.setAttribute("childCount", Integer.toString(container.getChildCount().intValue()));
                    }
                    element.setAttribute("restricted", booleanToInt(container.isRestricted()));
                    element.setAttribute("searchable", booleanToInt(container.isSearchable()));
                    Object title = container.getTitle();
                    if (title == null) {
                        Logger logger = log;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Missing 'dc:title' element for container: ");
                        stringBuilder.append(container.getId());
                        logger.warning(stringBuilder.toString());
                        title = UNKNOWN_TITLE;
                    }
                    String str = DC.NAMESPACE.URI;
                    XMLUtil.appendNewElementIfNotNull(document, element, "dc:title", title, str);
                    XMLUtil.appendNewElementIfNotNull(document, element, "dc:creator", container.getCreator(), str);
                    XMLUtil.appendNewElementIfNotNull(document, element, "upnp:writeStatus", container.getWriteStatus(), NAMESPACE.URI);
                    appendClass(document, element, container.getClazz(), "upnp:class", false);
                    for (Class appendClass : container.getSearchClasses()) {
                        appendClass(document, element, appendClass, "upnp:searchClass", true);
                    }
                    for (Class appendClass2 : container.getCreateClasses()) {
                        appendClass(document, element, appendClass2, "upnp:createClass", true);
                    }
                    Document document2 = document;
                    Element element2 = element;
                    DIDLObject dIDLObject = container;
                    appendProperties(document2, element2, dIDLObject, "upnp", NAMESPACE.class, NAMESPACE.URI);
                    appendProperties(document2, element2, dIDLObject, "dc", DC.NAMESPACE.class, DC.NAMESPACE.URI);
                    if (z) {
                        for (Item item : container.getItems()) {
                            if (item != null) {
                                generateItem(item, document, element);
                            }
                        }
                    }
                    for (Res res : container.getResources()) {
                        if (res != null) {
                            generateResource(res, document, element);
                        }
                    }
                    for (DescMeta descMeta : container.getDescMetadata()) {
                        if (descMeta != null) {
                            generateDescMetadata(descMeta, document, element);
                        }
                    }
                    return;
                }
                element = new StringBuilder();
                element.append("Missing parent id on container: ");
                element.append(container);
                throw new NullPointerException(element.toString());
            }
            element = new StringBuilder();
            element.append("Missing id on container: ");
            element.append(container);
            throw new NullPointerException(element.toString());
        }
        element = new StringBuilder();
        element.append("Missing 'upnp:class' element for container: ");
        element.append(container.getId());
        throw new RuntimeException(element.toString());
    }

    protected void generateItem(Item item, Document document, Element element) {
        if (item.getClazz() != null) {
            element = XMLUtil.appendNewElement(document, element, "item");
            if (item.getId() != null) {
                element.setAttribute("id", item.getId());
                if (item.getParentID() != null) {
                    element.setAttribute("parentID", item.getParentID());
                    if (item.getRefID() != null) {
                        element.setAttribute("refID", item.getRefID());
                    }
                    element.setAttribute("restricted", booleanToInt(item.isRestricted()));
                    Object title = item.getTitle();
                    if (title == null) {
                        Logger logger = log;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Missing 'dc:title' element for item: ");
                        stringBuilder.append(item.getId());
                        logger.warning(stringBuilder.toString());
                        title = UNKNOWN_TITLE;
                    }
                    String str = DC.NAMESPACE.URI;
                    XMLUtil.appendNewElementIfNotNull(document, element, "dc:title", title, str);
                    XMLUtil.appendNewElementIfNotNull(document, element, "dc:creator", item.getCreator(), str);
                    XMLUtil.appendNewElementIfNotNull(document, element, "upnp:writeStatus", item.getWriteStatus(), NAMESPACE.URI);
                    Document document2 = document;
                    Element element2 = element;
                    appendClass(document2, element2, item.getClazz(), "upnp:class", false);
                    DIDLObject dIDLObject = item;
                    appendProperties(document2, element2, dIDLObject, "upnp", NAMESPACE.class, NAMESPACE.URI);
                    appendProperties(document2, element2, dIDLObject, "dc", DC.NAMESPACE.class, DC.NAMESPACE.URI);
                    appendProperties(document2, element2, dIDLObject, Device.SEC_PREFIX, SEC.NAMESPACE.class, SEC.NAMESPACE.URI);
                    for (Res res : item.getResources()) {
                        if (res != null) {
                            generateResource(res, document, element);
                        }
                    }
                    for (DescMeta descMeta : item.getDescMetadata()) {
                        if (descMeta != null) {
                            generateDescMetadata(descMeta, document, element);
                        }
                    }
                    return;
                }
                element = new StringBuilder();
                element.append("Missing parent id on item: ");
                element.append(item);
                throw new NullPointerException(element.toString());
            }
            element = new StringBuilder();
            element.append("Missing id on item: ");
            element.append(item);
            throw new NullPointerException(element.toString());
        }
        element = new StringBuilder();
        element.append("Missing 'upnp:class' element for item: ");
        element.append(item.getId());
        throw new RuntimeException(element.toString());
    }

    protected void generateResource(Res res, Document document, Element element) {
        if (res.getValue() == null) {
            element = new StringBuilder();
            element.append("Missing resource URI value");
            element.append(res);
            throw new RuntimeException(element.toString());
        } else if (res.getProtocolInfo() != null) {
            document = XMLUtil.appendNewElement(document, element, "res", res.getValue());
            document.setAttribute("protocolInfo", res.getProtocolInfo().toString());
            if (res.getImportUri() != null) {
                document.setAttribute("importUri", res.getImportUri().toString());
            }
            if (res.getSize() != null) {
                document.setAttribute("size", res.getSize().toString());
            }
            if (res.getDuration() != null) {
                document.setAttribute("duration", res.getDuration());
            }
            if (res.getBitrate() != null) {
                document.setAttribute("bitrate", res.getBitrate().toString());
            }
            if (res.getSampleFrequency() != null) {
                document.setAttribute("sampleFrequency", res.getSampleFrequency().toString());
            }
            if (res.getBitsPerSample() != null) {
                document.setAttribute("bitsPerSample", res.getBitsPerSample().toString());
            }
            if (res.getNrAudioChannels() != null) {
                document.setAttribute("nrAudioChannels", res.getNrAudioChannels().toString());
            }
            if (res.getColorDepth() != null) {
                document.setAttribute("colorDepth", res.getColorDepth().toString());
            }
            if (res.getProtection() != null) {
                document.setAttribute("protection", res.getProtection());
            }
            if (res.getResolution() != null) {
                document.setAttribute("resolution", res.getResolution());
            }
        } else {
            element = new StringBuilder();
            element.append("Missing resource protocol info: ");
            element.append(res);
            throw new RuntimeException(element.toString());
        }
    }

    protected void generateDescMetadata(DescMeta descMeta, Document document, Element element) {
        if (descMeta.getId() == null) {
            element = new StringBuilder();
            element.append("Missing id of description metadata: ");
            element.append(descMeta);
            throw new RuntimeException(element.toString());
        } else if (descMeta.getNameSpace() != null) {
            document = XMLUtil.appendNewElement(document, element, "desc");
            document.setAttribute("id", descMeta.getId());
            document.setAttribute("nameSpace", descMeta.getNameSpace().toString());
            if (descMeta.getType() != null) {
                document.setAttribute("type", descMeta.getType());
            }
            populateDescMetadata(document, descMeta);
        } else {
            element = new StringBuilder();
            element.append("Missing namespace of description metadata: ");
            element.append(descMeta);
            throw new RuntimeException(element.toString());
        }
    }

    protected void populateDescMetadata(Element element, DescMeta descMeta) {
        if (descMeta.getMetadata() instanceof Document) {
            descMeta = ((Document) descMeta.getMetadata()).getDocumentElement().getChildNodes();
            for (int i = 0; i < descMeta.getLength(); i++) {
                Node item = descMeta.item(i);
                if (item.getNodeType() == (short) 1) {
                    element.appendChild(element.getOwnerDocument().importNode(item, true));
                }
            }
            return;
        }
        element = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown desc metadata content, please override populateDescMetadata(): ");
        stringBuilder.append(descMeta.getMetadata());
        element.warning(stringBuilder.toString());
    }

    protected void appendProperties(Document document, Element element, DIDLObject dIDLObject, String str, Class<? extends Property.NAMESPACE> cls, String str2) {
        for (Property property : dIDLObject.getPropertiesByNamespace(cls)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(":");
            stringBuilder.append(property.getDescriptorName());
            Object createElementNS = document.createElementNS(str2, stringBuilder.toString());
            element.appendChild(createElementNS);
            property.setOnElement(createElementNS);
        }
    }

    protected void appendClass(Document document, Element element, Class classR, String str, boolean z) {
        document = XMLUtil.appendNewElementIfNotNull(document, element, str, classR.getValue(), NAMESPACE.URI);
        if (classR.getFriendlyName() != null && classR.getFriendlyName().length() > null) {
            document.setAttribute("name", classR.getFriendlyName());
        }
        if (z) {
            document.setAttribute("includeDerived", Boolean.toString(classR.isIncludeDerived()));
        }
    }

    public void debugXML(String str) {
        if (log.isLoggable(Level.FINE)) {
            String str2 = "-------------------------------------------------------------------------------------";
            log.fine(str2);
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
            stringBuilder.append(str);
            logger.fine(stringBuilder.toString());
            log.fine(str2);
        }
    }
}
