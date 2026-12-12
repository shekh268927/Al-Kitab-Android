# Al-Kitab – বাংলা কুরআন অনুবাদ (Android Studio Project)

এটি আপনার আগের `Al-Kitab-Offline-Ready.html` অ্যাপকে Android WebView APK shell-এর মধ্যে রাখে। আগের সবুজ ডিজাইন, সূরা তালিকা, শব্দ সম্পাদনা, IndexedDB offline cache এবং backup/restore UI রাখা হয়েছে।

## গুরুত্বপূর্ণ বর্তমান সীমাবদ্ধতা

- এই প্যাকেজটি Android Studio source project; এখানে তৈরি/স্বাক্ষরিত APK নেই। এই build environment-এ Android SDK/Gradle নেই, তাই APK compile বা device-test করা হয়নি।
- HTML-এর আগের সংস্করণে ১১৪টি সূরার metadata আছে, কিন্তু সব আয়াত আগে থেকে bundled নয়। সূরা ১ এবং ১১২–১১৪-এর যাচাইকৃত offline sample আছে; অন্য সূরাগুলো প্রথমবার ইন্টারনেট থেকে Quran.com / AlQuran.cloud API দিয়ে এনে IndexedDB-তে cache হয়।
- তাই প্রথমবার ১১৪টি সূরা সম্পূর্ণ ডাউনলোড ও cache করতে ইন্টারনেট লাগবে। এরপর cache হওয়া সূরা offline-এ খোলা যাবে। প্রথমবার ডাউনলোড না করে সম্পূর্ণ offline ব্যবহারের দাবি করা যাবে না।
- অ্যাপের localStorage/IndexedDB ডেটা Android অ্যাপের private app data-তে থাকে; অ্যাপ uninstall বা app data clear করলে মুছে যেতে পারে। জরুরি সম্পাদনার জন্য Backup/Restore ব্যবহার করুন।
- Quran Foundation-এর word-by-word Bengali endpoint-এর বর্তমান auth requirements যাচাই করে API credentials ছাড়া নতুন integration যোগ করা হয়নি।

## APK তৈরি

1. কম্পিউটারে Android Studio খুলুন।
2. `Al-Kitab-Android` ফোল্ডারটি Open করুন।
3. Gradle Sync শেষ হতে দিন এবং Android SDK 35 ইনস্টল করুন।
4. Build → Build Bundle(s) / APK(s) → Build APK(s) নির্বাচন করুন।
5. Debug APK সাধারণত `app/build/outputs/apk/debug/app-debug.apk`-এ তৈরি হবে।
6. ফোনে ইনস্টল করার আগে APK-টি নিজের ডিভাইসে পরীক্ষা করুন। Play Store-এ প্রকাশের আগে release signing, privacy review এবং Quran data/licence review প্রয়োজন।

## উৎস ও লাইসেন্স নোট

- Quran.com API: https://api-docs.quran.com/docs/content_apis_versioned/4.0.0/verses-by-chapter-number/
- Quran Foundation Bengali word-by-word availability: https://api-docs.quran.foundation/docs/tutorials/faq/
- Tanzil Quran text licence: https://tanzil.net/docs/Text_License

Tanzil-এর আরবি পাঠ ব্যবহার করলে তাদের মূল পাঠ অপরিবর্তিত রাখতে হবে এবং উৎস/লাইসেন্স নোট দিতে হবে। অনুবাদ ও শব্দার্থের আলাদা প্রকাশনা-অনুমতি যাচাই করতে হবে।
