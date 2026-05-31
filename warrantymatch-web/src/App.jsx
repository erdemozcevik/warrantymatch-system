import './App.css'

function App() {
  const ozetKartlari = [
    { baslik: 'Müşteri', deger: '12 kayıt' },
    { baslik: 'Ürün', deger: '18 kayıt' },
    { baslik: 'Garanti Talebi', deger: '7 açık talep' },
    { baslik: 'Eşleşme Önerisi', deger: '4 öneri' },
  ]

  const eslesmeler = [
    {
      kaynak: 'Ahmet Yılmaz',
      verici: 'Ayşe Demir',
      urun: 'Model A - Siyah',
      parca: 'Sağ cam',
      durum: 'Önerildi',
    },
    {
      kaynak: 'Mehmet Kaya',
      verici: 'Zeynep Arslan',
      urun: 'Model B - Kahverengi',
      parca: 'Sol sap',
      durum: 'Kontrol edilecek',
    },
  ]

  return (
    <main className="sayfa">
      <header className="ust-menu">
        <div>
          <h1>Garanti Eşleştirme Sistemi</h1>
          <p>İade gelen ürünlerde sağlam parçaları eşleştirmek için küçük bir takip ekranı.</p>
        </div>

        <nav className="menu-linkleri" aria-label="Ana menü">
          <a href="#musteriler">Müşteriler</a>
          <a href="#urunler">Ürünler</a>
          <a href="#talepler">Garanti Talepleri</a>
          <a href="#eslesmeler">Eşleşmeler</a>
        </nav>
      </header>

      <section className="bilgi-alani">
        <div className="aciklama">
          <h2>Projenin Amacı</h2>
          <p>
            Aynı model ve renkteki ürünler arasında, bozuk parçanın yerine kullanılabilecek
            sağlam parçaları bulmak. Böylece garanti süreci daha düzenli takip edilebilir.
          </p>
        </div>

        <button className="islem-butonu" type="button">
          Eşleşmeleri Oluştur
        </button>
      </section>

      <section className="ozetler" aria-label="Kısa özetler">
        {ozetKartlari.map((kart) => (
          <div className="ozet-karti" key={kart.baslik}>
            <span>{kart.baslik}</span>
            <strong>{kart.deger}</strong>
          </div>
        ))}
      </section>

      <section className="tablo-alani" id="eslesmeler">
        <div className="bolum-basligi">
          <h2>Son Eşleşme Önerileri</h2>
          <p>Backend tarafındaki örnek mantığa göre hazırlanmış basit görünüm.</p>
        </div>

        <table>
          <thead>
            <tr>
              <th>Kaynak Müşteri</th>
              <th>Verici Müşteri</th>
              <th>Ürün</th>
              <th>Parça</th>
              <th>Durum</th>
            </tr>
          </thead>
          <tbody>
            {eslesmeler.map((eslesme) => (
              <tr key={`${eslesme.kaynak}-${eslesme.parca}`}>
                <td>{eslesme.kaynak}</td>
                <td>{eslesme.verici}</td>
                <td>{eslesme.urun}</td>
                <td>{eslesme.parca}</td>
                <td>{eslesme.durum}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </section>
    </main>
  )
}

export default App
