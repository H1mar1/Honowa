# CLAUDE.md

Honowa（ほんのわ）のリポジトリ。作業前に `docs/ほんのわ_要件定義書.md`（仕様の正）を読むこと。

## 進め方

- **土台（`feature/setup`）は Claude が完成させた**（2026-12-22 にユーザーが選択）。
- **Phase1 の機能からは Kotonowa と同じ進め方にする**。Claude は依存の追加、ファイルとパッケージの作成、骨組みと穴埋め（`____`）、`TODO` コメントまでを担当し、Kotlin の中身はユーザーが書く。ユーザーが「書いて」と言ったときだけ実装する。
- 説明の仕方（中学生の初心者でもわかる説明・1 行ずつの文法解説・「今どこ／次に何を／何に繋がるか」）は Kotonowa の `CLAUDE.md` §2〜§3 と同じルールに従う（`~/Documents/develop/Kotonowa/CLAUDE.md`）。
- フェーズごとに機能単位のブランチを作り、PR で main にマージする。

## 現在の状態

- `feature/setup`：Hilt・Navigation（下の 5 タブ）・Room・DataStore・Coil・テーマ（Zen Maru Gothic、ココア色とピンク）を導入。各タブは仮の画面（`PlaceholderScreen`）。
- Firebase はまだ入っていない。Firebase Console でプロジェクトを作って `app/google-services.json` を置いてから、`google-services` プラグインと Firebase の依存を足す。
- CameraX・ML Kit はバーコード読み取りを作るときに足す。

## ビルド

Mac には JDK が入っていないので、Android Studio 同梱の JBR を使う。

```sh
export JAVA_HOME="/Applications/Android Studio.app/Contents/jbr/Contents/Home"
./gradlew :app:assembleDebug
./gradlew :app:installDebug
./gradlew :app:testDebugUnitTest
```

## 既知の注意点

- **Hilt は 2.60.1 以上が必須**（2.57.2 以下は AGP 9 で消えた API を使っていて失敗する）。
- **`gradle.properties` の `android.disallowKotlinSourceSets=false` は KSP の回避策。** KSP 2.0.2 が AGP 9 の built-in Kotlin に未対応のため。KSP が対応したら削除する。
- `hiltViewModel()` は `androidx.hilt.lifecycle.viewmodel.compose` から import する（`androidx.hilt.navigation.compose` の方は非推奨）。
- フォントはダウンロード式。初回起動ではダウンロードが終わるまで標準フォントで表示される。
- ダイナミックカラーは使わない（ほんのわの色を保つため）。ダークモードは未対応（要件定義書 §7 のバックログ）。

## パッケージ構成

要件定義書 §8.3 のとおり。依存の向きは `presentation → domain ← data`（domain は何にも依存しない）。テーマは `presentation/common/theme/`、画面の切り替えは `presentation/navigation/`。
